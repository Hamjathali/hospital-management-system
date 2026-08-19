package com.hospital.gateway_service.dto;

import lombok.Data;

@Data
public class DoctorDTO {

    private Long id;
    private String name;
    private String specialization;
    private Integer experience;
    private Long hospitalId;
}