package com.hospital.patient_service.entity;

import java.io.Serializable;

import jakarta.persistence.*;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import lombok.Data;

@Entity
@Data
public class Patient implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private Long doctorId;

    @NotBlank(message = "Name is required")
    private String name;

    private int age;
    
    @NotBlank(message = "Disease is required")
    private String disease;

    @NotBlank(message = "Blood Pressure is required")
    @Column(name = "blood_pressure") 
    private String bloodPressure;   // e.g., "120/80"

    @NotNull(message = "Temperature is required")
    @Column(name = "temperature") 
    private Double temperature;
}