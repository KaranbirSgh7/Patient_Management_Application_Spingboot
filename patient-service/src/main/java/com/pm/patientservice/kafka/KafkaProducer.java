package com.pm.patientservice.kafka;


import com.pm.patientservice.model.Patient;
import obs.PatientEvent;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducer {

    private static final Logger log = LoggerFactory.getLogger(KafkaProducer.class);

    private final KafkaTemplate<String, byte[]> kafkaTemplate;


    public KafkaProducer(KafkaTemplate<String, byte[]> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendEvent(Patient patient) {

        PatientEvent patientEvent = PatientEvent.newBuilder()
                .setId(patient.getId().toString()).setName(patient.getName()).setEmail(patient.getEmail())
                .setEventType("PATIENT_CREATED").build();

        try {
            kafkaTemplate.send("Patient",patientEvent.toByteArray());
        }catch (Exception e){
            log.error("Error while sending event: {}",patientEvent.toString());
        }

    }



}
