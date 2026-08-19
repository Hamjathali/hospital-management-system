package com.hospital.gateway_service.service;

import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

import com.hospital.gateway_service.dto.DoctorDTO;
import com.hospital.gateway_service.dto.PatientDTO;
import com.hospital.gateway_service.dto.GraphQLRequest;
import com.hospital.gateway_service.dto.GraphQLResponse;

import reactor.core.publisher.Mono;

import java.util.List;

@Service
public class GatewayService {

    private final WebClient.Builder webClientBuilder;

    public GatewayService(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    public Mono<PatientDTO> getPatient(Long id) {

        return webClientBuilder.build()
                .get()
                .uri("http://patient-service/patients/{id}", id)
                .retrieve()
                .bodyToMono(PatientDTO.class)

                .flatMap(patient ->

                        webClientBuilder.build()
                                .get()
                                .uri("http://doctor-service/doctors/{id}", patient.getDoctorId())
                                .retrieve()
                                .bodyToMono(DoctorDTO.class)

                                .map(doctor -> {
                                    patient.setDoctor(doctor);
                                    return patient;
                                })
                );
    }

    public Mono<List<PatientDTO>> getAllPatients() {

        return webClientBuilder.build()
                .get()
                .uri("http://patient-service/patients")
                .retrieve()
                .bodyToFlux(PatientDTO.class)
                .collectList();
    }

    public Mono<DoctorDTO> getDoctor(Long id) {

        System.out.println("========== Gateway Service ==========");
        System.out.println("Fetching doctor with id : " + id);

        return webClientBuilder.build()
                .get()
                .uri("http://doctor-service/doctors/{id}", id)
                .retrieve()
                .bodyToMono(DoctorDTO.class)
                .doOnNext(doctor ->
                        System.out.println("Doctor Response : " + doctor))
                .doOnError(error ->
                        System.out.println("Error : " + error.getMessage()));
    }

    public Mono<List<DoctorDTO>> getAllDoctors() {

        return webClientBuilder.build()
                .get()
                .uri("http://doctor-service/doctors")
                .retrieve()
                .bodyToFlux(DoctorDTO.class)
                .collectList();
    }

    public Mono<GraphQLResponse> createPatient(
            Long doctorId,
            String name,
            Integer age,
            String disease,
            String bloodPressure,
            Double temperature) {

        String mutation = String.format("""
            mutation {
            createPatient(
                doctorId:%d,
                name:"%s",
                age:%d,
                disease:"%s",
                bloodPressure:"%s",
                temperature:%f
            ){
                id
                doctorId
                name
                age
                disease
                bloodPressure
                temperature
            }
            }
            """,
            doctorId,
            name,
            age,
            disease,
            bloodPressure,
            temperature);

        GraphQLRequest request = new GraphQLRequest();
        request.setQuery(mutation);

        return webClientBuilder.build()
                .post()
                .uri("http://patient-service/graphql")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GraphQLResponse.class);
    }

    public Mono<GraphQLResponse> updatePatient(
            Long id,
            Long doctorId,
            String name,
            Integer age,
            String disease,
            String bloodPressure,
            Double temperature) {

        String mutation = String.format("""
            mutation {
            updatePatient(
                id:%d,
                doctorId:%d,
                name:"%s",
                age:%d,
                disease:"%s",
                bloodPressure:"%s",
                temperature:%f
            ){
                id
                doctorId
                name
                age
                disease
                bloodPressure
                temperature
            }
            }
            """,
            id,
            doctorId,
            name,
            age,
            disease,
            bloodPressure,
            temperature);

        GraphQLRequest request = new GraphQLRequest();
        request.setQuery(mutation);

        return webClientBuilder.build()
                .post()
                .uri("http://patient-service/graphql")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GraphQLResponse.class);
    }

    public Mono<GraphQLResponse> deletePatient(Long id) {

        String mutation = String.format("""
            mutation {
                deletePatient(id:%d)
            }
            """, id);

        GraphQLRequest request = new GraphQLRequest();
        request.setQuery(mutation);

        return webClientBuilder.build()
                .post()
                .uri("http://patient-service/graphql")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GraphQLResponse.class);
    }

    // ================= CREATE DOCTOR =================

    public Mono<GraphQLResponse> createDoctor(
            String name,
            String specialization,
            Integer experience,
            Long hospitalId) {

        String mutation = String.format("""
            mutation {
                createDoctor(
                    name:"%s",
                    specialization:"%s",
                    experience:%d,
                    hospitalId:%d
                ){
                    id
                    name
                    specialization
                    experience
                    hospitalId
                }
            }
            """,
            name,
            specialization,
            experience,
            hospitalId);

        GraphQLRequest request = new GraphQLRequest();
        request.setQuery(mutation);

        return webClientBuilder.build()
                .post()
                .uri("http://doctor-service/graphql")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GraphQLResponse.class);
    }



    // ================= UPDATE DOCTOR =================

    public Mono<GraphQLResponse> updateDoctor(
            Long id,
            String name,
            String specialization,
            Integer experience,
            Long hospitalId) {

        String mutation = String.format("""
            mutation {
                updateDoctor(
                    id:%d,
                    name:"%s",
                    specialization:"%s",
                    experience:%d,
                    hospitalId:%d
                ){
                    id
                    name
                    specialization
                    experience
                    hospitalId
                }
            }
            """,
            id,
            name,
            specialization,
            experience,
            hospitalId);

        GraphQLRequest request = new GraphQLRequest();
        request.setQuery(mutation);

        return webClientBuilder.build()
                .post()
                .uri("http://doctor-service/graphql")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GraphQLResponse.class);
    }



    // ================= DELETE DOCTOR =================

    public Mono<GraphQLResponse> deleteDoctor(Long id) {

        String mutation = String.format("""
            mutation {
                deleteDoctor(id:%d)
            }
            """, id);

        GraphQLRequest request = new GraphQLRequest();
        request.setQuery(mutation);

        return webClientBuilder.build()
                .post()
                .uri("http://doctor-service/graphql")
                .bodyValue(request)
                .retrieve()
                .bodyToMono(GraphQLResponse.class);
    }
}