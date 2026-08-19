package com.hospital.patient_service.graphql;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.hospital.patient_service.entity.Patient;
import com.hospital.patient_service.service.PatientService;

@Controller
public class PatientQueryController {

    private final PatientService service;

    public PatientQueryController(PatientService service) {
        this.service = service;
    }

    @QueryMapping
    public List<Patient> patients() {
        System.out.println("====== Patients Query ======");
        return service.getAllPatients();
    }

    @QueryMapping
    public Patient patient(@Argument Long id) {
        System.out.println("====== Doctors Query ======");
        return service.getPatientById(id);
    }

}