import React, { useEffect, useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";


function AdminDashboard() {
  const [patients, setPatients] = useState([]);
  const [doctors, setDoctors] = useState([]);

  const navigate = useNavigate();

  const token = localStorage.getItem("token");

  // 🔥 Fetch Data
  useEffect(() => {
    fetchPatients();
    fetchDoctors();
  }, []);

  const fetchPatients = async () => {
  try {
    const res = await axios.get("http://localhost:8080/patients", {
      headers: { Authorization: "Bearer " + token }
    });

    console.log("API RESPONSE:", res.data);

    // 🔥 FIX HERE
    if (Array.isArray(res.data)) {
      setPatients(res.data);
    } else if (Array.isArray(res.data.data)) {
      setPatients(res.data.data);
    } else {
      setPatients([]); // fallback
    }

  } catch (err) {
    console.error(err);
  }
};

  const fetchDoctors = async () => {
    try {
      const res = await axios.get("http://localhost:8080/doctors", {
        headers: { Authorization: "Bearer " + token }
      });
      setDoctors(res.data);
    } catch (err) {
      console.error(err);
    }
  };

  // 🔥 Delete Patient
  const deletePatient = async (id) => {
    try {
      await axios.delete(`http://localhost:8080/patients/${id}`, {
        headers: { Authorization: "Bearer " + token }
      });
      fetchPatients(); // refresh
    } catch (err) {
      console.error(err);
    }
  };

  // delete doctor
  const deleteDoctor = async (id) => {
  try {
    await axios.delete(`http://localhost:8080/doctors/${id}`, {
      headers: { Authorization: "Bearer " + token }
    });
    fetchDoctors(); // refresh list
  } catch (err) {
    console.error(err);
  }
};

  return (
    <div style={{ padding: "20px" }}>
      <h2>Admin Dashboard</h2>

      {/* 🔥 Overview */}
      <div style={{ display: "flex", gap: "20px", marginBottom: "20px" }}>
        <div style={{ border: "1px solid black", padding: "10px" }}>
          <h3>Total Patients</h3>
          <p>{patients.length}</p>
        </div>

        <div style={{ border: "1px solid black", padding: "10px" }}>
          <h3>Total Doctors</h3>
          <p>{doctors.length}</p>
        </div>
      </div>

      {/* 🔥 Actions */}
      <div style={{ marginBottom: "20px" }}>
        <button onClick={() => navigate("/add-patient")}>
          Add Patient
        </button>

        <button onClick={() => navigate("/patients")}>
          View Patients
        </button>

        <button onClick={() => navigate("/doctors")}>
          View Doctors
        </button>

        <button onClick={() => navigate("/add-doctor")}>
          Add Doctor
        </button>
      </div>

      {/* 🔥 Patients Table */}
      <h3>Patients List</h3>

      <table border="1" cellPadding="10">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Disease</th>
            <th>BP</th>
            <th>Temp</th>
            <th>Actions</th>
          </tr>
        </thead>

        <tbody>
          {patients && patients.length > 0 ? (
            patients.map((p) => (
              <tr key={p.id}>
                <td>{p.id}</td>
                <td>{p.name}</td>
                <td>{p.disease}</td>
                <td>{p.bloodPressure}</td>
                <td>{p.temperature}</td>
                <td>
                  <button onClick={() => deletePatient(p.id)}>
                    Delete
                  </button>
                </td>
              </tr>
            ))
            ) : (
              <tr>
                <td colSpan="6">No Patients Found</td>
              </tr>
              ) }
          </tbody>
        </table>

        <h3>Doctors List</h3>
        <table border="1" cellPadding="10">
          <thead>
            <tr>
              <th>ID</th>
              <th>Name</th>
              <th>Specialization</th>
              <th>Experience</th>
              <th>Actions</th>
            </tr>
          </thead>

          <tbody>
            {doctors && doctors.length > 0 ? (
              doctors.map((d) => (
                <tr key={d.id}>
                  <td>{d.id}</td>
                  <td>{d.name}</td>
                  <td>{d.specialization}</td>
                  <td>{d.experience}</td>
                  <td>
                    <button onClick={() => deleteDoctor(d.id)}>
                      Delete
                    </button>
                  </td>
                </tr>
              ))
            ) : (
              <tr>
                <td colSpan="4">No Doctors Found</td>
              </tr>
            )}
          </tbody>
        </table>      


      </div>
      

  
  );
  
}

export default AdminDashboard;