package com.hospital.doctor_service.grpc;

import com.hospital.grpc.*;
import com.hospital.doctor_service.entity.Doctor;
import com.hospital.doctor_service.service.DoctorService;

import net.devh.boot.grpc.server.service.GrpcService;
import io.grpc.stub.StreamObserver;

import java.util.List;

@GrpcService
public class DoctorGrpcService extends DoctorServiceGrpc.DoctorServiceImplBase {

    private final DoctorService doctorService;

    public DoctorGrpcService(DoctorService doctorService) {
        this.doctorService = doctorService;
    }

    // 🔹 CREATE
    @Override
    public void createDoctor(DoctorRequest request,
                             StreamObserver<DoctorResponse> responseObserver) {

        Doctor d = new Doctor();
        d.setName(request.getName());
        d.setSpecialization(request.getSpecialization());
        d.setExperience(request.getExperience());
        d.setHospitalId(request.getHospitalId());

        Doctor saved = doctorService.saveDoctor(d);

        DoctorResponse response = mapToResponse(saved);

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    // 🔹 GET ALL
    @Override
    public void getAllDoctors(Empty request,
                              StreamObserver<DoctorList> responseObserver) {

        List<Doctor> doctors = doctorService.getAllDoctors();

        DoctorList.Builder listBuilder = DoctorList.newBuilder();

        for (Doctor d : doctors) {
            listBuilder.addDoctors(mapToResponse(d));
        }

        responseObserver.onNext(listBuilder.build());
        responseObserver.onCompleted();
    }

    // 🔹 GET BY ID
    @Override
    public void getDoctorById(DoctorIdRequest request,
                            StreamObserver<DoctorResponse> responseObserver) {

        Doctor doctor = doctorService.getDoctorById(request.getId());

        DoctorResponse response = DoctorResponse.newBuilder()
                .setId(doctor.getId())
                .setName(doctor.getName())
                .setSpecialization(doctor.getSpecialization())
                .setExperience(doctor.getExperience())
                .setHospitalId(doctor.getHospitalId())
                .build();

        responseObserver.onNext(response);
        responseObserver.onCompleted();
    }

    // 🔹 UPDATE
    @Override
    public void updateDoctor(DoctorRequest request,
                             StreamObserver<DoctorResponse> responseObserver) {

        Doctor updated = new Doctor();
        updated.setName(request.getName());
        updated.setSpecialization(request.getSpecialization());
        updated.setExperience(request.getExperience());
        updated.setHospitalId(request.getHospitalId());

        Doctor result = doctorService.updateDoctor(request.getId(), updated);

        responseObserver.onNext(mapToResponse(result));
        responseObserver.onCompleted();
    }

    // 🔹 DELETE
    @Override
    public void deleteDoctor(DoctorIdRequest request,
                             StreamObserver<Empty> responseObserver) {

        doctorService.deleteDoctor(request.getId());

        responseObserver.onNext(Empty.newBuilder().build());
        responseObserver.onCompleted();
    }


    // 🔥 COMMON MAPPER
    private DoctorResponse mapToResponse(Doctor d) {
        return DoctorResponse.newBuilder()
                .setId(d.getId())
                .setName(d.getName())
                .setSpecialization(d.getSpecialization())
                .setExperience(d.getExperience())
                .setHospitalId(d.getHospitalId())
                .build();
    }
}