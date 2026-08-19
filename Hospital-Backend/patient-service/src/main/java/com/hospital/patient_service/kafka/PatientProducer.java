package com.hospital.patient_service.kafka;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.hospital.patient_service.dto.PatientCreatedEvent;

@Service
public class PatientProducer {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public PatientProducer(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void publishPatientCreated(PatientCreatedEvent event) {

        kafkaTemplate.send(
                "patient-created-topic",
                event
        );

        System.out.println(
                "Patient Event Sent : "
                        + event.getName()
        );
    }
}