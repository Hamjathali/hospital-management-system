package com.hospital.doctor_service.service;

import com.hospital.doctor_service.entity.Doctor;
import com.hospital.doctor_service.repository.DoctorRepository;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository repo;

    public DoctorService(DoctorRepository repo) {
        this.repo = repo;
    }

    // CREATE
    public Doctor saveDoctor(Doctor doctor) {
        return repo.save(doctor);
    }

    // READ ALL
    public List<Doctor> getAllDoctors() {
        return repo.findAll();
    }

    // READ BY ID
    public Doctor getDoctorById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));
    }

    // UPDATE
    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        Doctor existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        existing.setName(updatedDoctor.getName());
        existing.setSpecialization(updatedDoctor.getSpecialization());
        existing.setExperience(updatedDoctor.getExperience());
        // existing.setHospital(updatedDoctor.getHospital());
        existing.setHospitalId(updatedDoctor.getHospitalId());

        return repo.save(existing);
    }

    // DELETE
    public void deleteDoctor(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Doctor not found");
        }
        repo.deleteById(id);
    }
}