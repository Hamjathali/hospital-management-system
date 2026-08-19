package com.hospital.doctor_service.graphql;

import java.util.List;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.hospital.doctor_service.entity.Doctor;
import com.hospital.doctor_service.service.DoctorService;

@Controller
public class DoctorQueryController {

    private final DoctorService service;

    public DoctorQueryController(DoctorService service) {
        this.service = service;
    }

    @QueryMapping
    public List<Doctor> doctors() {
        return service.getAllDoctors();
    }

    @QueryMapping
    public Doctor doctor(@Argument Long id) {
        return service.getDoctorById(id);
    }
}