import React, { useEffect, useState } from "react";
import axios from "axios";

function Doctors() {
  const [doctors, setDoctors] = useState([]);

  const token = localStorage.getItem("token"); // ✅ important

  useEffect(() => {
    axios.get("http://localhost:8080/doctors", {
      headers: {
        Authorization: "Bearer " + token   // ✅ pass token
      }
    })
      .then((res) => {
        console.log("DOCTORS:", res.data);

        // 🔥 handle response safely
        if (Array.isArray(res.data)) {
          setDoctors(res.data);
        } else if (Array.isArray(res.data.data)) {
          setDoctors(res.data.data);
        } else {
          setDoctors([]);
        }
      })
      .catch((err) => {
        console.error("DOCTOR ERROR:", err);
      });
  }, [token]);

  return (
    <div>
      <h2>Doctors</h2>

      <table border="1" cellPadding="10">
        <thead>
          <tr>
            <th>ID</th>
            <th>Name</th>
            <th>Specialization</th>
            <th>Experience</th>
          </tr>
        </thead>

        <tbody>
          {doctors.length > 0 ? (
            doctors.map((d) => (
              <tr key={d.id}>
                <td>{d.id}</td>
                <td>{d.name}</td>
                <td>{d.specialization}</td>
                <td>{d.experience}</td>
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

export default Doctors;