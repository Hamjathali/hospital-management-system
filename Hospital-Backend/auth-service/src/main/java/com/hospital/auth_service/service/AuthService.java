// package com.hospital.auth_service.service;

// import org.springframework.stereotype.Service;
// import lombok.RequiredArgsConstructor;

// import com.hospital.auth_service.entity.User;
// import com.hospital.auth_service.repository.UserRepository;

// @Service
// @RequiredArgsConstructor
// public class AuthService {

//     private final UserRepository repo;
//     private final RestTemplate restTemplate;

//     public AuthService(RestTemplate restTemplate) {
//         this.restTemplate = restTemplate;
//     }

//     //REGISTER
//     public User register(User user) {
//         return repo.save(user);
//     }

//     // REGISTER
//     // 🔥 If PATIENT → create in patient-service
//     @Override
//     public User register(User user) {
//     if (user.getRole().equalsIgnoreCase("PATIENT")) {

//         String url = "http://localhost:8080/patients";

//         Map<String, Object> patientRequest = new HashMap<>();
//         patientRequest.put("name", user.getUsername());
//         patientRequest.put("age", 25);
//         patientRequest.put("disease", "N/A");
//         patientRequest.put("bloodPressure", "N/A");
//         patientRequest.put("temperature", "N/A");
//         patientRequest.put("doctorId", 1);

//         Map response = restTemplate.postForObject(url, patientRequest, Map.class);

//         Integer patientId = (Integer) response.get("id");

//         user.setPatientId(Long.valueOf(patientId)); // ✅ MAPPING
//     }

//     return userRepository.save(user);
// }

//     // LOGIN
//     public User login(String username, String password) {
//         User user = repo.findByUsername(username)
//                 .orElseThrow(() -> new RuntimeException("User not found"));

//         if (!user.getPassword().equals(password)) {
//             throw new RuntimeException("Invalid password");
//         }

//         return user;
//     }

//     // UPDATE
//     public User updateUser(Long id, User updatedUser) {

//         User user = repo.findById(id)
//                 .orElseThrow(() -> new RuntimeException("User not found"));

//         user.setUsername(updatedUser.getUsername());
//         user.setPassword(updatedUser.getPassword());
//         user.setRole(updatedUser.getRole());

//         return repo.save(user);
//     }

//     // DELETE
//     public String deleteUser(Long id) {

//         if (!repo.existsById(id)) {
//             throw new RuntimeException("User not found");
//         }

//         repo.deleteById(id);
//         return "User deleted successfully";
//     }
// }

package com.hospital.auth_service.service;

import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;

import com.hospital.auth_service.entity.User;
import com.hospital.auth_service.repository.UserRepository;

import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;
import java.util.List;


@Service
@RequiredArgsConstructor
public class AuthService {

    private final UserRepository repo;
    private final RestTemplate restTemplate;

    // ✅ REGISTER
    public User register(User user) {
        return repo.save(user);
    }

    // ✅ LOGIN
    public User login(String username, String password) {
        User user = repo.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPassword().equals(password)) {
            throw new RuntimeException("Invalid password");
        }

        return user;
    }

    // ✅ GET ALL USERS
    public List<User> getAllUsers() {
        return repo.findAll();
    }

    // ✅ GET USER BY ID
    public User getUserById(Long id) {
        return repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
    }

    // ✅ UPDATE
    public User updateUser(Long id, User updatedUser) {

        User user = repo.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));

        user.setUsername(updatedUser.getUsername());
        user.setPassword(updatedUser.getPassword());
        user.setRole(updatedUser.getRole());
        user.setPatientId(updatedUser.getPatientId());

        return repo.save(user);
    }

    // ✅ DELETE
    public String deleteUser(Long id) {

        if (!repo.existsById(id)) {
            throw new RuntimeException("User not found");
        }

        repo.deleteById(id);
        return "User deleted successfully";
    }
}