// import React, { useState } from "react";
// import axios from "axios";
// import { useNavigate } from "react-router-dom";

// function Login() {
//   const [data, setData] = useState({ email: "", password: "" });
//   const navigate = useNavigate();

//   const handleChange = (e) => {
//     setData({ ...data, [e.target.name]: e.target.value });
//   };

//   const handleLogin = async (e) => {
//     e.preventDefault();

//     try {
//       const res = await axios.post("http://localhost:8080/auth/login", data);

//       const role = res.data.role; // backend must send role

//       // 🔥 Role-based navigation
//       if (role === "ADMIN") navigate("/admin");
//       else if (role === "DOCTOR") navigate("/doctor");
//       else if (role === "PATIENT") navigate("/patient");

//     } catch (err) {
//       alert("Login Failed");
//     }
//   };

//   return (
//     <div>
//       <h2>Login</h2>

//       <form onSubmit={handleLogin}>
//         <input name="email" placeholder="Email" onChange={handleChange} />
//         <input name="password" type="password" placeholder="Password" onChange={handleChange} />

//         <button type="submit">Login</button>
//       </form>
//     </div>
//   );
// }

// export default Login;

import React, { useState } from "react";
import axios from "axios";
import { useNavigate } from "react-router-dom";

function Login() {
  const [data, setData] = useState({
    username: "",
    password: ""
  });

  const [error, setError] = useState("");
  const navigate = useNavigate();

  const handleChange = (e) => {
    setData({
      ...data,
      [e.target.name]: e.target.value
    });
  };

  const handleLogin = async (e) => {
    e.preventDefault();

    try {
      const res = await axios.post(
        // "http://localhost:8083/auth/login",
        "http://localhost:8080/auth/login",
        data
      );
      console.log(res.data);

      const token = res.data.token;
      const role = res.data.role;

      // ✅ Store in localStorage
      localStorage.setItem("token", token);
      localStorage.setItem("role", role);
      localStorage.setItem("username", res.data.username);

      // ✅ Role-based navigation
      if (role === "ADMIN") {
        navigate("/admin");
      } else if (role === "DOCTOR") {
        navigate("/doctor");
      } else if (role === "PATIENT") {
        navigate("/patient");
      } else {
        navigate("/");
      }

    } catch (err) {
      console.error(err);
      setError("Invalid username or password");
    }
  };

  return (
    <div style={{ textAlign: "center", marginTop: "50px" }}>
      <h2>Login</h2>

      <form onSubmit={handleLogin}>
        <input
          type="text"
          name="username"
          placeholder="Username"
          value={data.username}
          onChange={handleChange}
          required
        />
        <br /><br />

        <input
          type="password"
          name="password"
          placeholder="Password"
          value={data.password}
          onChange={handleChange}
          required
        />
        <br /><br />

        <button type="submit">Login</button>
      </form>

      {/* ❌ Error message */}
      {error && <p style={{ color: "red" }}>{error}</p>}
    </div>
  );
}

export default Login;