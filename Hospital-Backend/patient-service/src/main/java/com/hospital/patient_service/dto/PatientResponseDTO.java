package com.hospital.patient_service.dto;

import lombok.Data;

@Data
public class PatientResponseDTO {

    private Long id;
    private String name;
    private int age;
    private String disease;
    private String bloodPressure;
    private Double temperature;

    private DoctorDTO doctor;   // merged data
}