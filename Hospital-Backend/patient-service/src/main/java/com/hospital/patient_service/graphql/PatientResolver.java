package com.hospital.patient_service.graphql;

import org.springframework.graphql.data.method.annotation.SchemaMapping;
import org.springframework.stereotype.Controller;
import org.springframework.web.reactive.function.client.WebClient;

import com.hospital.patient_service.dto.DoctorDTO;
import com.hospital.patient_service.entity.Patient;

@Controller
public class PatientResolver {

    private final WebClient.Builder builder;

    public PatientResolver(WebClient.Builder builder) {
        this.builder = builder;
    }

    @SchemaMapping(typeName = "Patient", field = "doctor")
    public DoctorDTO doctor(Patient patient) {

        return builder.build()
                .get()
                .uri("http://doctor-service/doctors/{id}", patient.getDoctorId())
                .retrieve()
                .bodyToMono(DoctorDTO.class)
                .block();   // GraphQL resolver is synchronous here
    }
}