import React, { useState } from "react";
import axios from "axios";

function AddDoctor() {
  const [doctor, setDoctor] = useState({
    name: "",
    specialization: "",
    experience: "",
    hospitalId: ""
  });

  const handleChange = (e) => {
    setDoctor({
      ...doctor,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      const token = localStorage.getItem("token");

      await axios.post("http://localhost:8080/doctors", {
        ...doctor,
        experience: Number(doctor.experience),   // ✅ convert to number
        hospitalId: Number(doctor.hospitalId)    // ✅ convert to number
      }, {
        headers: {
          Authorization: "Bearer " + token
        }
      });

      alert("Doctor Added Successfully");

      setDoctor({
        name: "",
        specialization: "",
        experience: "",
        hospitalId: ""
      });

    } catch (error) {
      console.error(error);
      alert("Error adding doctor");
    }
  };

  return (
    <div>
      <h2>Add Doctor</h2>

      <form onSubmit={handleSubmit}>
        <input
          name="name"
          placeholder="Doctor Name"
          value={doctor.name}
          onChange={handleChange}
        />

        <input
          name="specialization"
          placeholder="Specialization"
          value={doctor.specialization}
          onChange={handleChange}
        />

        <input
          name="experience"
          placeholder="Experience (years)"
          value={doctor.experience}
          onChange={handleChange}
        />

        <input
          name="hospitalId"
          placeholder="Hospital ID"
          value={doctor.hospitalId}
          onChange={handleChange}
        />

        <button type="submit">Add Doctor</button>
      </form>
    </div>
  );
}

export default AddDoctor;