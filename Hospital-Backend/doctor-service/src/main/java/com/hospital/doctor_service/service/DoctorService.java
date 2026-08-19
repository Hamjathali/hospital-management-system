package com.hospital.doctor_service.service;

import com.hospital.doctor_service.entity.Doctor;
import com.hospital.doctor_service.repository.DoctorRepository;

import org.springframework.stereotype.Service;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.CacheEvict;

import java.util.List;

@Service
public class DoctorService {

    private final DoctorRepository repo;

    public DoctorService(DoctorRepository repo) {
        this.repo = repo;
    }


    @CachePut(value = "doctors", key = "#result.id")
    public Doctor saveDoctor(Doctor doctor) {
        System.out.println("Saving Doctor to Database...");
        return repo.save(doctor);
    }


    public List<Doctor> getAllDoctors() {
        return repo.findAll();
    }


    @Cacheable(value = "doctors", key = "#id")
    public Doctor getDoctorById(Long id) {

        System.out.println("Fetching Doctor From Database...");
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found with id: " + id));
    }


    @CachePut(value = "doctors", key = "#id")
    public Doctor updateDoctor(Long id, Doctor updatedDoctor) {
        Doctor existing = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        existing.setName(updatedDoctor.getName());
        existing.setSpecialization(updatedDoctor.getSpecialization());
        existing.setExperience(updatedDoctor.getExperience());
        existing.setHospitalId(updatedDoctor.getHospitalId());

        return repo.save(existing);
    }


    @CacheEvict(value = "doctors", key = "#id")
    public void deleteDoctor(Long id) {
        if (!repo.existsById(id)) {
            throw new RuntimeException("Doctor not found");
        }
        repo.deleteById(id);
    }
}