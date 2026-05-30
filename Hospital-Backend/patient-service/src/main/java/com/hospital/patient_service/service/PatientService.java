package com.hospital.patient_service.service;

import com.hospital.patient_service.entity.Patient;
import com.hospital.patient_service.repository.PatientRepository;
import org.springframework.stereotype.Service;

import com.hospital.patient_service.dto.*;
import com.hospital.patient_service.feign.DoctorClient;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository repository;
    private final DoctorClient doctorClient;

    public PatientService(PatientRepository repository, DoctorClient doctorClient) {
        this.repository = repository;
        this.doctorClient = doctorClient;
    }

    // ✅ CREATE
    public Patient savePatient(Patient patient) {
        return repository.save(patient);
    }

    // ✅ GET ALL
    public List<Patient> getAllPatients() {
        return repository.findAll();
    }

    // ✅ GET BY ID
    public Patient getPatientById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id " + id));
    }

    // ✅ UPDATE
    public Patient updatePatient(Long id, Patient updatedPatient) {
        Patient existing = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        existing.setName(updatedPatient.getName());
        existing.setAge(updatedPatient.getAge());
        existing.setDisease(updatedPatient.getDisease());
        existing.setBloodPressure(updatedPatient.getBloodPressure());
        existing.setTemperature(updatedPatient.getTemperature());

        existing.setDoctorId(updatedPatient.getDoctorId());
        return repository.save(existing);
    }

    // ✅ DELETE
    public String deletePatient(Long id) {
        repository.deleteById(id);
        return "Patient deleted successfully";
    }

    public PatientResponseDTO getPatientWithDoctor(Long id) {

    Patient patient = repository.findById(id)
            .orElseThrow(() -> new RuntimeException("Patient not found"));

    // 🔥 Call Doctor Service
    DoctorDTO doctor = doctorClient.getDoctorById(patient.getDoctorId());

    // 🔥 Build response
    PatientResponseDTO response = new PatientResponseDTO();

    response.setId(patient.getId());
    response.setName(patient.getName());
    response.setAge(patient.getAge());
    response.setDisease(patient.getDisease());
    response.setBloodPressure(patient.getBloodPressure());
    response.setTemperature(patient.getTemperature());

    response.setDoctor(doctor);

    return response;
}
}