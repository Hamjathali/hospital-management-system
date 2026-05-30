// import { BrowserRouter, Routes, Route, Link } from "react-router-dom";
// import Patients from "./components/Patients";
// import Doctors from "./components/DoctorDashboard";
// import AddPatient from "./components/AddPatient";
// import Login from "./components/Login";

// function App() {
//   return (
//     <BrowserRouter>
//       <nav>
//         <Link to="/patients">Patients</Link> | 
//         <Link to="/doctors">Doctors</Link> | 
//         <Link to="/add">Add Patient</Link> | 
//         <Link to="/login">Login</Link>
//       </nav>

//       <Routes>
//         <Route path="/" element={<Patients />} />
//         <Route path="/patients" element={<Patients />} />
//         <Route path="/doctors" element={<Doctors />} />
//         <Route path="/add" element={<AddPatient />} />
//         <Route path="/login" element={<Login />} />
//       </Routes>
//     </BrowserRouter>
//   );
// }

// export default App;

import { BrowserRouter, Routes, Route } from "react-router-dom";
import Patients from "./components/Patients";
import DoctorDashboard from "./components/DoctorDashboard";
import AddPatient from "./components/AddPatient";
import Login from "./components/Login";
import Home from "./components/Home";
import Register from "./components/Register";
import PatientDashboard from "./components/PatientDashboard";
import AdminDashboard from "./components/AdminDashboard";
import Doctors from "./components/Doctors";
import AddDoctor from "./components/AddDoctor";

function App() {
  return (
    <BrowserRouter>
      <Routes>

        {/* Home */}
        <Route path="/" element={<Home />} />

        {/* Auth */}
        <Route path="/register" element={<Register />} />
        <Route path="/login" element={<Login />} />

        {/* Dashboards */}
        {/* <Route path="/admin" element={<AdminDashboard />} /> */}
        <Route path="/admin" element={<AdminDashboard />} />
        <Route path="/doctor" element={<DoctorDashboard />} />
        <Route path="/patient" element={<PatientDashboard />} />

        {/* Patient Features */}
        <Route path="/patients" element={<Patients />} />
        <Route path="/add-patient" element={<AddPatient />} />
        <Route path="/doctors" element={<Doctors />} />
        <Route path="/add-doctor" element={<AddDoctor />} />

      </Routes>
    </BrowserRouter>
    
  );
}
console.log(Login);
export default App;