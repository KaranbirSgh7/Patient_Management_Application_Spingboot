package com.pm.patientservice.service;

import com.pm.patientservice.Util.PatientUtil;
import com.pm.patientservice.dto.CreateValidateGroup;
import com.pm.patientservice.dto.RequestPatientDTO;
import com.pm.patientservice.dto.ResponsePatientDTO;
import com.pm.patientservice.exception.EmailExistException;
import com.pm.patientservice.exception.PatientNotFound;
import com.pm.patientservice.grpc.BillingServiceGrpcClient;
import com.pm.patientservice.kafka.KafkaProducer;
import com.pm.patientservice.model.Patient;
import com.pm.patientservice.repository.PatientRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.validation.annotation.Validated;

import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

@Service
public class PatientService {

    private final PatientRepository patientRepository;
    private final BillingServiceGrpcClient client;
    private final KafkaProducer kafkaProducer;

    public PatientService(PatientRepository patientRepository , BillingServiceGrpcClient client, KafkaProducer kafkaProducer) {
        this.patientRepository = patientRepository;
        this.client=client;
        this.kafkaProducer = kafkaProducer;
    }

    public List<ResponsePatientDTO> findAll() {
        List<Patient> patients =patientRepository.findAll();
        return patients.stream().map(PatientUtil::getResponsePatientDTO).toList();
    }

    public ResponsePatientDTO savePatient(RequestPatientDTO requestPatientDTO) {
        String email=requestPatientDTO.getEmail();
        if(patientRepository.existsPatientByEmail(email)){
            throw new EmailExistException(email+" already exists.");
        }
        Patient patient=PatientUtil.toModel(requestPatientDTO);
        Patient finalPatient=patientRepository.save(patient);
        client.createBillingAccount(finalPatient.getId().toString(), finalPatient.getName(),finalPatient.getEmail());
        kafkaProducer.sendEvent(finalPatient);
        return PatientUtil.getResponsePatientDTO(finalPatient);
    }


    public ResponsePatientDTO updatePatient(UUID id, RequestPatientDTO requestPatientDTO) {
        Patient patient= patientRepository.getPatientById(id);
        String email=requestPatientDTO.getEmail();
        if( patientRepository.existsByEmailAndIdNot(email,id)){
            throw new EmailExistException(email+" already exists.");
        }
        patient.setName(requestPatientDTO.getName());
        patient.setEmail(requestPatientDTO.getEmail());
        patient.setAddress(requestPatientDTO.getAddress());
        patient.setBirthDate(LocalDate.parse(requestPatientDTO.getBirthDate()));
        Patient savedPatient=patientRepository.save(patient);
        return PatientUtil.getResponsePatientDTO(savedPatient);
    }


    public String deletePatient(UUID id) {

        if(!patientRepository.existsById(id)){
            throw new PatientNotFound(id.toString());
        }
        patientRepository.deleteById(id);
        return id.toString();
    }
}