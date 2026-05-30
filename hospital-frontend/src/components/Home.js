import React from "react";
import { useNavigate } from "react-router-dom";

function Home() {
  const navigate = useNavigate();

  return (
    <div style={{ textAlign: "center", marginTop: "50px" }}>
      <h1>Hospital Management System</h1>

      <button onClick={() => navigate("/register")}>
        Register
      </button>

      <button onClick={() => navigate("/login")} style={{ marginLeft: "10px" }}>
        Login
      </button>
      <button onClick={() => navigate("/patients")} style={{ marginLeft: "10px" }}>
        patients
      </button>
      <button onClick={() => navigate("/DoctorDashboard")} style={{ marginLeft: "10px" }}>
        Doctors
      </button>
    </div>
  );
}

export default Home;