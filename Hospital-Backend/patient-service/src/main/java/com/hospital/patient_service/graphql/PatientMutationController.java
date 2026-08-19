package com.hospital.patient_service.graphql;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

import com.hospital.patient_service.entity.Patient;
import com.hospital.patient_service.service.PatientService;

@Controller
public class PatientMutationController {

    private final PatientService service;

    public PatientMutationController(PatientService service) {
        this.service = service;
    }

    @MutationMapping
    public Patient createPatient(
            @Argument Long doctorId,
            @Argument String name,
            @Argument Integer age,
            @Argument String disease,
            @Argument String bloodPressure,
            @Argument Double temperature) {

        Patient patient = new Patient();

        patient.setDoctorId(doctorId);
        patient.setName(name);
        patient.setAge(age);
        patient.setDisease(disease);
        patient.setBloodPressure(bloodPressure);
        patient.setTemperature(temperature);

        return service.savePatient(patient);
    }

    @MutationMapping
    public Patient updatePatient(
            @Argument Long id,
            @Argument Long doctorId,
            @Argument String name,
            @Argument Integer age,
            @Argument String disease,
            @Argument String bloodPressure,
            @Argument Double temperature) {

        Patient patient = new Patient();

        patient.setDoctorId(doctorId);
        patient.setName(name);
        patient.setAge(age);
        patient.setDisease(disease);
        patient.setBloodPressure(bloodPressure);
        patient.setTemperature(temperature);

        return service.updatePatient(id, patient);
    }

    @MutationMapping
    public String deletePatient(@Argument Long id) {

        return service.deletePatient(id);
    }
}