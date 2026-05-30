package com.hospital.patient_service.feign;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import com.hospital.patient_service.dto.DoctorDTO;
import com.hospital.patient_service.config.FeignConfig;

@FeignClient(name = "doctor-service", configuration = FeignConfig.class)   // Eureka name
public interface DoctorClient {

    @GetMapping("/doctors/{id}")
    DoctorDTO getDoctorById(@PathVariable Long id);
}