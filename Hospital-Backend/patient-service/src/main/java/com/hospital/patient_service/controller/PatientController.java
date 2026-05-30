package com.hospital.patient_service.controller;

import com.hospital.patient_service.entity.Patient;
import com.hospital.patient_service.service.PatientService;
import org.springframework.web.bind.annotation.*;

import com.hospital.patient_service.dto.PatientResponseDTO;

import jakarta.validation.Valid;

import java.util.List;

@RestController
@RequestMapping("/patients")
// @CrossOrigin(origins = "*")
public class PatientController {

    private final PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }

    @PostMapping
    public Patient createPatient(@Valid @RequestBody Patient patient) {
        return service.savePatient(patient);
    }

    // GET ALL
    @GetMapping
    public List<Patient> getAll() {
        return service.getAllPatients();
    }

    // GET BY ID
    @GetMapping("/{id}")
    public Patient getById(@PathVariable Long id) {
        return service.getPatientById(id);
    }


    @GetMapping("/{id}/full")
    public PatientResponseDTO getFullPatient(@PathVariable Long id) {
        return service.getPatientWithDoctor(id);
    }

    // UPDATE
    @PutMapping("/{id}")
    public Patient update(@PathVariable Long id, @RequestBody Patient patient) {
        return service.updatePatient(id, patient);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String delete(@PathVariable Long id) {
        return service.deletePatient(id);
    }
}