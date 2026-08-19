package com.hospital.doctor_service.graphql;

import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.stereotype.Controller;

import com.hospital.doctor_service.entity.Doctor;
import com.hospital.doctor_service.service.DoctorService;

@Controller
public class DoctorMutationController {

    private final DoctorService service;

    public DoctorMutationController(DoctorService service) {
        this.service = service;
    }

    @MutationMapping
    public Doctor createDoctor(
            @Argument String name,
            @Argument String specialization,
            @Argument Integer experience,
            @Argument Long hospitalId) {

        Doctor doctor = new Doctor();

        doctor.setName(name);
        doctor.setSpecialization(specialization);
        doctor.setExperience(experience);
        doctor.setHospitalId(hospitalId);

        return service.saveDoctor(doctor);
    }

    @MutationMapping
    public Doctor updateDoctor(
            @Argument Long id,
            @Argument String name,
            @Argument String specialization,
            @Argument Integer experience,
            @Argument Long hospitalId) {

        Doctor doctor = new Doctor();

        doctor.setName(name);
        doctor.setSpecialization(specialization);
        doctor.setExperience(experience);
        doctor.setHospitalId(hospitalId);

        return service.updateDoctor(id, doctor);
    }

    @MutationMapping
    public String deleteDoctor(@Argument Long id) {

        service.deleteDoctor(id);

        return "Doctor deleted successfully";
    }
}