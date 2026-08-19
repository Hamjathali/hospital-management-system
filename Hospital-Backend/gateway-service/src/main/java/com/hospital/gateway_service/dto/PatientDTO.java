package com.hospital.gateway_service.dto;

import lombok.Data;

@Data
public class PatientDTO {

    private Long id;
    private Long doctorId;
    private String name;
    private int age;
    private String disease;
    private String bloodPressure;
    private Double temperature;

    // GraphQL nested object
    private DoctorDTO doctor;
}