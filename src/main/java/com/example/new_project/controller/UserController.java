package com.example.new_project.controller;

import com.example.new_project.dto.UserRequestDTO;
import com.example.new_project.dto.UserResponseDTO;
import com.example.new_project.model.User;
import com.example.new_project.repository.UserRepository;
import com.example.new_project.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200")
public class UserController {

    @Autowired
    private UserService userService;

    @Autowired
    private UserRepository userRepository;

    @GetMapping
    public List<UserResponseDTO> getAllUsers() {
        return userService.getAllUsers().stream().map(user -> {
            UserResponseDTO dto = new UserResponseDTO();
            dto.setId(user.getId());
            dto.setName(user.getName());
            dto.setEmail(user.getEmail());
            dto.setRole(user.getRole());
            dto.setFileName(user.getFileName());
            return dto;
        }).collect(Collectors.toList());
    }

    @PostMapping
    public User saveUser(@ModelAttribute UserRequestDTO user) {
        return userService.saveUser(user);
    }

    @PutMapping("/{id}")
    public User updateUser(@PathVariable Long id, @ModelAttribute UserRequestDTO userDTO,
                           @RequestParam(value = "fileData", required = false) MultipartFile file) throws IOException {
        return userService.updateUserWithFile(
                id,
                userDTO.getName(),
                userDTO.getEmail(),
                userDTO.getRole(),
                file);
    }
    @PostMapping("/upload")
    public ResponseEntity<String> uploadUserWithFile(
            @RequestParam("file") MultipartFile file,
            @RequestParam("name") String name,
            @RequestParam("email") String email,
            @RequestParam("role") String role) {
        try {
            userService.saveUserWithFile(name, email, role, file);
            return ResponseEntity.ok("User and file saved successfully");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("Error: " + e.getMessage());
        }
    }

    @GetMapping("/download-document/{userId}")
    public ResponseEntity<byte[]> downloadDocument(@PathVariable Long userId) {

        return userRepository.findById(userId)
                .filter(user -> user.getFileData() != null)
                .map(user -> ResponseEntity.ok()
                        .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + user.getFileName() + "\"")
                        .body(user.getFileData()))
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public void deleteUser(@PathVariable Long id) {
        userService.deleteUser(id);
    }
}