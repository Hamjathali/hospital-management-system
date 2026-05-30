import React, { useEffect, useState } from "react";
import axios from "axios";

function Patients() {
  const [patients, setPatients] = useState([]); // ✅ FIX

  const token = localStorage.getItem("token");

  useEffect(() => {
    axios.get("http://localhost:8080/patients", {
      headers: {
        Authorization: "Bearer " + token
      }
    })
      .then((res) => {
        console.log("DATA:", res.data);

        // handle both formats
        if (Array.isArray(res.data)) {
          setPatients(res.data);
        } else if (Array.isArray(res.data.data)) {
          setPatients(res.data.data);
        } else {
          setPatients([]);
        }
      })
      .catch((err) => {
        console.error("ERROR:", err);
      });
  }, [token]);

  return (
    <div>
      <h2>Patients</h2>

      <table border="1" cellPadding="10">
        <thead>
          <tr>
            <th>Name</th>
            <th>Age</th>
            <th>Disease</th>
            <th>Temp</th>
            <th>BP</th>
            <th>Doctor ID</th>
          </tr>
        </thead>

        <tbody>
          {patients.length > 0 ? (
            patients.map((p) => (
              <tr key={p.id}>
                <td>{p.name}</td>
                <td>{p.age}</td>
                <td>{p.disease}</td>
                <td>{p.temperature}</td>
                <td>{p.bloodPressure}</td>
                <td>{p.doctorId}</td>
              </tr>
            ))
          ) : (
            <tr>
              <td colSpan="6">No Patients Found</td>
            </tr>
          )}
        </tbody>
      </table>
    </div>
  );
}

export default Patients;