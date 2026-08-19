package com.hospital.gateway_service.graphql;

import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;

import com.hospital.gateway_service.dto.DoctorDTO;
import com.hospital.gateway_service.dto.PatientDTO;
import com.hospital.gateway_service.service.GatewayService;

import reactor.core.publisher.Mono;

@Controller
public class PatientResolver {

    private final GatewayService service;

    public PatientResolver(GatewayService service) {
        this.service = service;
    }

    @SchemaMapping(typeName = "Patient", field = "doctor")
    public Mono<DoctorDTO> doctor(PatientDTO patient) {

        System.out.println("Loading doctor for patient...");
        System.out.println("DoctorId = " + patient.getDoctorId());

        return service.getDoctor(patient.getDoctorId());
    }
}