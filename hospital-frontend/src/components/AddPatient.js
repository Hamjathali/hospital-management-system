import React, { useState } from "react";
import axios from "axios";

function AddPatient() {
  const [patient, setPatient] = useState({
    doctorId: "",
    name: "",
    age: "",
    disease: "",
    bloodPressure: "",
    temperature: ""
  });

  const handleChange = (e) => {
    setPatient({
      ...patient,
      [e.target.name]: e.target.value
    });
  };

  const handleSubmit = async (e) => {
  e.preventDefault();

  try {
    const token = localStorage.getItem("token");
    console.log("TOKEN:", token);
    console.log("FORM SUBMITTED");

    await axios.post("http://localhost:8080/patients", patient, {
      headers: {
        Authorization: "Bearer " + token
      }
    });

    alert("Patient Added Successfully");

    setPatient({
      doctorId: "",
      name: "",
      age: "",
      disease: "",
      bloodPressure: "",
      temperature: ""
    });

  } catch (error) {
    console.error(error);
    alert("Error adding patient");
  }
};

  return (
    <div>
      <h2>Add Patient</h2>

      <form onSubmit={handleSubmit}>
        <input name="doctorId" placeholder="Doctor ID" value={patient.doctorId} onChange={handleChange} />
        <input name="name" placeholder="Name" value={patient.name} onChange={handleChange} />
        <input name="age" placeholder="Age" value={patient.age} onChange={handleChange} />
        <input name="disease" placeholder="Disease" value={patient.disease} onChange={handleChange} />
        <input name="bloodPressure" placeholder="BP (120/80)" value={patient.bloodPressure} onChange={handleChange} />
        <input name="temperature" placeholder="Temperature" value={patient.temperature} onChange={handleChange} />

        <button type="submit">Add Patient</button>
      </form>
    </div>
  );
}

export default AddPatient;