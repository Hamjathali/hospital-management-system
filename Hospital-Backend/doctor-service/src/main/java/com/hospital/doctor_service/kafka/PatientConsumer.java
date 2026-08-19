package com.hospital.doctor_service.kafka;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.hospital.doctor_service.dto.PatientCreatedEvent;

@Service
public class PatientConsumer {

    @KafkaListener(
            topics = "patient-created-topic",
            groupId = "doctor-group"
    )
    public void consume(PatientCreatedEvent event) {

        System.out.println("====================================");
        System.out.println("PATIENT EVENT RECEIVED");
        System.out.println("====================================");

        System.out.println("Patient ID      : " + event.getId());
        System.out.println("Doctor ID       : " + event.getDoctorId());
        System.out.println("Name            : " + event.getName());
        System.out.println("Age             : " + event.getAge());
        System.out.println("Disease         : " + event.getDisease());
        System.out.println("Blood Pressure  : " + event.getBloodPressure());
        System.out.println("Temperature     : " + event.getTemperature());

        System.out.println("====================================");
    }
}