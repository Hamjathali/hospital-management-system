import React, { useEffect, useState } from "react";
import axios from "axios";

function Doctors() {
  const [doctors, setDoctors] = useState([]);

  useEffect(() => {
    axios.get("http://localhost:8082/doctors")
      .then((res) => {
      console.log("DATA:",res.data);
      setDoctors(res.data);
      })
      .catch((err) => {
        console.error(err)
      });
  }, []);

  return (
    <div>
      <h2>Doctors Das</h2>
      <ul>
        {doctors.map((d) => (
          <li key={d.id}>
            {d.name} - {d.specialization} - {d.experience}
          </li>
        ))}
      </ul>
    </div>
  );
}

export default Doctors;