package com.hospital.patient_service.service;

import com.hospital.patient_service.entity.Patient;
import com.hospital.patient_service.repository.PatientRepository;
import org.springframework.stereotype.Service;

import com.hospital.patient_service.dto.*;

import com.hospital.patient_service.kafka.PatientProducer;
import com.hospital.patient_service.dto.PatientCreatedEvent;

import org.springframework.cache.annotation.Cacheable;
import org.springframework.cache.annotation.CachePut;
import org.springframework.cache.annotation.CacheEvict;

// ADD gRPC
import com.hospital.grpc.*;
import net.devh.boot.grpc.client.inject.GrpcClient;

import java.util.List;

@Service
public class PatientService {

    private final PatientRepository repository;
    private final PatientProducer patientProducer;




    @GrpcClient("doctor-service")
    private DoctorServiceGrpc.DoctorServiceBlockingStub doctorStub;


    public PatientService(PatientRepository repository, PatientProducer patientProducer) {
        this.repository = repository;
        this.patientProducer = patientProducer;
    }


    @CachePut(value = "patients", key = "#result.id")
    public Patient savePatient(Patient patient) {
       
        Patient savedPatient = repository.save(patient);

        PatientCreatedEvent event = new PatientCreatedEvent();

        event.setId(savedPatient.getId());
        event.setDoctorId(savedPatient.getDoctorId());
        event.setName(savedPatient.getName());
        event.setAge(savedPatient.getAge());
        event.setDisease(savedPatient.getDisease());
        event.setBloodPressure(savedPatient.getBloodPressure());
        event.setTemperature(savedPatient.getTemperature());

        patientProducer.publishPatientCreated(event);

        return savedPatient;
    }

    public List<Patient> getAllPatients() {
        return repository.findAll();
    }


    @Cacheable(value = "patients", key = "#id")
    public Patient getPatientById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found with id " + id));
    }


    @CachePut(value = "patients", key = "#id")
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


    @CacheEvict(value = "patients", key = "#id")
    public String deletePatient(Long id) {
        repository.deleteById(id);
        return "Patient deleted successfully";
    }

    // MAIN METHOD (gRPC CALL HERE)
    public PatientResponseDTO getPatientWithDoctor(Long id) {

        Patient patient = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        // gRPC CALL
        DoctorResponse doctorResponse = doctorStub.getDoctorById(
                DoctorIdRequest.newBuilder()
                        .setId(patient.getDoctorId())
                        .build()
        );

        // Convert gRPC → DTO
        DoctorDTO doctorDTO = new DoctorDTO();
        doctorDTO.setId(doctorResponse.getId());
        doctorDTO.setName(doctorResponse.getName());
        doctorDTO.setSpecialization(doctorResponse.getSpecialization());
        doctorDTO.setExperience(doctorResponse.getExperience());
        doctorDTO.setHospitalId(doctorResponse.getHospitalId());

        // Build final response
        PatientResponseDTO response = new PatientResponseDTO();

        response.setId(patient.getId());
        response.setName(patient.getName());
        response.setAge(patient.getAge());
        response.setDisease(patient.getDisease());
        response.setBloodPressure(patient.getBloodPressure());
        response.setTemperature(patient.getTemperature());

        response.setDoctor(doctorDTO);

        return response;
    }
}