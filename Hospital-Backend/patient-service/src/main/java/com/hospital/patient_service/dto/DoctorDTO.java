package com.hospital.patient_service.dto;

import lombok.Data;

@Data
public class DoctorDTO {

    private Long id;
    private String name;
    private String specialization;
    private int experience;
    private String hospital;
    private Long hospitalId;
}