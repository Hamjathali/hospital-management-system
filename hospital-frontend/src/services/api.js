import axios from "axios";

const API = axios.create({
  baseURL: "http://localhost:8081",
});

// Basic Auth (for now)
API.interceptors.request.use((config) => {
//   const username = "user";
//   const password = "password";
    const username = localStorage.getItem("username");
    const password = localStorage.getItem("password");

  const token = btoa(`${username}:${password}`);
  config.headers.Authorization = `Basic ${token}`;

  return config;
});

export default API;