package com.hospital.patient_service.dto;

import lombok.Data;

@Data
public class PatientCreatedEvent {

    private Long id;
    private Long doctorId;
    private String name;
    private int age;
    private String disease;
    private String bloodPressure;
    private Double temperature;
}