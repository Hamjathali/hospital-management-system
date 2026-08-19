package com.hospital.patient_service.grpc;


import com.hospital.patient_service.repository.PatientRepository;
import io.grpc.stub.StreamObserver;
import net.devh.boot.grpc.server.service.GrpcService;

import com.hospital.patient_service.kafka.PatientProducer;
import com.hospital.patient_service.dto.PatientCreatedEvent;

import java.util.List;

@GrpcService
public class PatientGrpcService extends PatientServiceGrpc.PatientServiceImplBase {

    private final PatientRepository repository;
    private final PatientProducer patientProducer;

    public PatientGrpcService(PatientRepository repository, PatientProducer patientProducer) {
        this.repository = repository;
        this.patientProducer = patientProducer;
    }

    @Override
    public void getPatientById(PatientIdRequest request,
            StreamObserver<com.hospital.patient_service.grpc.Patient> responseObserver) {

        
        com.hospital.patient_service.entity.Patient entity =
                repository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

    
        com.hospital.patient_service.grpc.Patient response =
                com.hospital.patient_service.grpc.Patient.newBuilder()
                        .setId(entity.getId())
                        .setDoctorId(entity.getDoctorId())
                        .setName(entity.getName())
                        .setAge(entity.getAge())
                        .setDisease(entity.getDisease())
                        .setBloodPressure(entity.getBloodPressure())
                        .setTemperature(entity.getTemperature())
                        .build();

        
        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    
    @Override
    public void getAllPatients(com.google.protobuf.Empty request,
            StreamObserver<PatientList> responseObserver) {

        
        List<com.hospital.patient_service.entity.Patient> entityList =
                repository.findAll();

        
        PatientList.Builder listBuilder = PatientList.newBuilder();

        for (com.hospital.patient_service.entity.Patient entity : entityList) {

            com.hospital.patient_service.grpc.Patient grpcPatient =
                    com.hospital.patient_service.grpc.Patient.newBuilder()
                            .setId(entity.getId())
                            .setDoctorId(entity.getDoctorId())
                            .setName(entity.getName())
                            .setAge(entity.getAge())
                            .setDisease(entity.getDisease())
                            .setBloodPressure(entity.getBloodPressure())
                            .setTemperature(entity.getTemperature())
                            .build();

            listBuilder.addPatients(grpcPatient);
        }

        
        responseObserver.onNext(listBuilder.build());
        responseObserver.onCompleted();
    }

    @Override
    public void createPatient(Patient request,
                            StreamObserver<Patient> responseObserver) {

        com.hospital.patient_service.entity.Patient entity =
                new com.hospital.patient_service.entity.Patient();

        entity.setDoctorId(request.getDoctorId());
        entity.setName(request.getName());
        entity.setAge(request.getAge());
        entity.setDisease(request.getDisease());
        entity.setBloodPressure(request.getBloodPressure());
        entity.setTemperature(request.getTemperature());

        entity = repository.save(entity);

        // ===========================
        // Publish Kafka Event
        // ===========================

        PatientCreatedEvent event = new PatientCreatedEvent();

        event.setId(entity.getId());
        event.setDoctorId(entity.getDoctorId());
        event.setName(entity.getName());
        event.setAge(entity.getAge());
        event.setDisease(entity.getDisease());
        event.setBloodPressure(entity.getBloodPressure());
        event.setTemperature(entity.getTemperature());

        patientProducer.publishPatientCreated(event);

        Patient response = Patient.newBuilder()
                .setId(entity.getId())
                .setDoctorId(entity.getDoctorId())
                .setName(entity.getName())
                .setAge(entity.getAge())
                .setDisease(entity.getDisease())
                .setBloodPressure(entity.getBloodPressure())
                .setTemperature(entity.getTemperature())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void updatePatient(Patient request,
                            StreamObserver<Patient> responseObserver) {

        com.hospital.patient_service.entity.Patient entity =
                repository.findById(request.getId())
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        entity.setDoctorId(request.getDoctorId());
        entity.setName(request.getName());
        entity.setAge(request.getAge());
        entity.setDisease(request.getDisease());
        entity.setBloodPressure(request.getBloodPressure());
        entity.setTemperature(request.getTemperature());

        entity = repository.save(entity);

        Patient response = Patient.newBuilder()
                .setId(entity.getId())
                .setDoctorId(entity.getDoctorId())
                .setName(entity.getName())
                .setAge(entity.getAge())
                .setDisease(entity.getDisease())
                .setBloodPressure(entity.getBloodPressure())
                .setTemperature(entity.getTemperature())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    @Override
    public void deletePatient(PatientIdRequest request,
                            StreamObserver<DeleteResponse> responseObserver) {

        repository.deleteById(request.getId());

        DeleteResponse response = DeleteResponse.newBuilder()
                .setMessage("Patient deleted successfully")
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }
}