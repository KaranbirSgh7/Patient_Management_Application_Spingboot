package com.pm.patientservice.Util;

import com.pm.patientservice.dto.RequestPatientDTO;
import com.pm.patientservice.dto.ResponsePatientDTO;
import com.pm.patientservice.model.Patient;

import java.time.LocalDate;

import java.time.LocalDateTime;

public class PatientUtil {

    public static ResponsePatientDTO getResponsePatientDTO(Patient patient) {
        ResponsePatientDTO responsePatientDTO = new ResponsePatientDTO();
        responsePatientDTO.setId(patient.getId().toString());
        responsePatientDTO.setName(patient.getName());
        responsePatientDTO.setAddress(patient.getAddress());
        responsePatientDTO.setBirthDate(patient.getBirthDate().toString());
        responsePatientDTO.setEmail(patient.getEmail());
        return responsePatientDTO;

    }


    public static Patient toModel(RequestPatientDTO requestPatientDTO) {
        Patient patient = new Patient();
        patient.setAddress(requestPatientDTO.getAddress());
        patient.setEmail(requestPatientDTO.getEmail());
        patient.setName(requestPatientDTO.getName());
        patient.setBirthDate(LocalDate.parse(requestPatientDTO.getBirthDate()));
        patient.setRegistrationDate(LocalDate.parse(requestPatientDTO.getRegisteredDate()));
        return patient;
    }
}
