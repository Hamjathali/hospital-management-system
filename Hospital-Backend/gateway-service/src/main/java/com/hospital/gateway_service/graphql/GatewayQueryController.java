package com.hospital.gateway_service.graphql;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.hospital.gateway_service.dto.DoctorDTO;
import com.hospital.gateway_service.dto.PatientDTO;
import com.hospital.gateway_service.service.GatewayService;

import graphql.schema.DataFetchingEnvironment;
import reactor.core.publisher.Mono;

import java.util.List;

@Controller
public class GatewayQueryController {

    private final GatewayService service;
    private final ObjectMapper mapper = new ObjectMapper();

    public GatewayQueryController(GatewayService service) {
        this.service = service;
        System.out.println("========== CONTROLLER LOADED ==========");
    }

    // ===========================================================
    // PATIENT QUERY
    // ===========================================================

    @QueryMapping
    public Mono<PatientDTO> patient(
            @Argument Long id,
            DataFetchingEnvironment env) {

        String role = env.getGraphQlContext().get("role");

        if (!"PATIENT".equals(role) && !"ADMIN".equals(role)) {
            throw new RuntimeException("Access Denied");
        }

        return service.getPatient(id);
    }

    // ===========================================================
    // DOCTOR QUERY
    // ===========================================================

    @QueryMapping
    public Mono<DoctorDTO> doctor(
            @Argument Long id,
            DataFetchingEnvironment env) {

        String role = env.getGraphQlContext().get("role");

        if (!"DOCTOR".equals(role) && !"ADMIN".equals(role)) {
            throw new RuntimeException("Access Denied");
        }

        return service.getDoctor(id);
    }

    @QueryMapping
    public Mono<List<PatientDTO>> patients(DataFetchingEnvironment env) {

        String role = env.getGraphQlContext().get("role");

        if (!"PATIENT".equals(role) && !"ADMIN".equals(role)) {
            throw new RuntimeException("Access Denied");
        }

        return service.getAllPatients();
    }

    @QueryMapping
    public Mono<List<DoctorDTO>> doctors(DataFetchingEnvironment env) {

        String role = env.getGraphQlContext().get("role");

        if (!"DOCTOR".equals(role) && !"ADMIN".equals(role)) {
            throw new RuntimeException("Access Denied");
        }

        return service.getAllDoctors();
    }

    // ===========================================================
    // CREATE PATIENT
    // PATIENT + ADMIN
    // ===========================================================

    @MutationMapping
    public Mono<PatientDTO> createPatient(

            @Argument Long doctorId,
            @Argument String name,
            @Argument Integer age,
            @Argument String disease,
            @Argument String bloodPressure,
            @Argument Double temperature,
            DataFetchingEnvironment env) {

        String role = env.getGraphQlContext().get("role");

        if (!"PATIENT".equals(role) && !"ADMIN".equals(role)) {
            throw new RuntimeException("Access Denied");
        }

        return service.createPatient(
                doctorId,
                name,
                age,
                disease,
                bloodPressure,
                temperature)
                .map(response ->
                        mapper.convertValue(
                                response.getData().get("createPatient"),
                                PatientDTO.class));
    }

    // ===========================================================
    // UPDATE PATIENT
    // PATIENT + ADMIN
    // ===========================================================

    @MutationMapping
    public Mono<PatientDTO> updatePatient(

            @Argument Long id,
            @Argument Long doctorId,
            @Argument String name,
            @Argument Integer age,
            @Argument String disease,
            @Argument String bloodPressure,
            @Argument Double temperature,
            DataFetchingEnvironment env) {

        String role = env.getGraphQlContext().get("role");

        if (!"PATIENT".equals(role) && !"ADMIN".equals(role)) {
            throw new RuntimeException("Access Denied");
        }

        return service.updatePatient(
                id,
                doctorId,
                name,
                age,
                disease,
                bloodPressure,
                temperature)
                .map(response ->
                        mapper.convertValue(
                                response.getData().get("updatePatient"),
                                PatientDTO.class));
    }

    // ===========================================================
    // DELETE PATIENT
    // PATIENT + ADMIN
    // ===========================================================

    @MutationMapping
    public Mono<String> deletePatient(
            @Argument Long id,
            DataFetchingEnvironment env) {

        String role = env.getGraphQlContext().get("role");

        if (!"PATIENT".equals(role) && !"ADMIN".equals(role)) {
            throw new RuntimeException("Access Denied");
        }

        return service.deletePatient(id)
                .map(response ->
                        (String) response.getData().get("deletePatient"));
    }

    // ===========================================================
    // CREATE DOCTOR
    // DOCTOR + ADMIN
    // ===========================================================

    @MutationMapping
    public Mono<DoctorDTO> createDoctor(

            @Argument String name,
            @Argument String specialization,
            @Argument Integer experience,
            @Argument Long hospitalId,
            DataFetchingEnvironment env) {

        String role = env.getGraphQlContext().get("role");

        if (!"DOCTOR".equals(role) && !"ADMIN".equals(role)) {
            throw new RuntimeException("Access Denied");
        }

        return service.createDoctor(
                name,
                specialization,
                experience,
                hospitalId)
                .map(response ->
                        mapper.convertValue(
                                response.getData().get("createDoctor"),
                                DoctorDTO.class));
    }

    // ===========================================================
    // UPDATE DOCTOR
    // DOCTOR + ADMIN
    // ===========================================================

    @MutationMapping
    public Mono<DoctorDTO> updateDoctor(

            @Argument Long id,
            @Argument String name,
            @Argument String specialization,
            @Argument Integer experience,
            @Argument Long hospitalId,
            DataFetchingEnvironment env) {

        String role = env.getGraphQlContext().get("role");

        if (!"DOCTOR".equals(role) && !"ADMIN".equals(role)) {
            throw new RuntimeException("Access Denied");
        }

        return service.updateDoctor(
                id,
                name,
                specialization,
                experience,
                hospitalId)
                .map(response ->
                        mapper.convertValue(
                                response.getData().get("updateDoctor"),
                                DoctorDTO.class));
    }

    // ===========================================================
    // DELETE DOCTOR
    // DOCTOR + ADMIN
    // ===========================================================

    @MutationMapping
    public Mono<String> deleteDoctor(
            @Argument Long id,
            DataFetchingEnvironment env) {

        String role = env.getGraphQlContext().get("role");

        if (!"DOCTOR".equals(role) && !"ADMIN".equals(role)) {
            throw new RuntimeException("Access Denied");
        }

        return service.deleteDoctor(id)
                .map(response ->
                        (String) response.getData().get("deleteDoctor"));
    }
}