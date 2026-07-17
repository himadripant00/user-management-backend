package com.example.new_project.service;

import com.example.new_project.model.User;
import com.example.new_project.dto.UserRequestDTO;
import com.example.new_project.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.io.IOException;
import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getAllUsers() {
        return userRepository.findAll();
    }

    // Handles simple user creation using DTO
    public User saveUser(UserRequestDTO dto) {
        User user = new User();
        try{
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setRole(dto.getRole());
        user.setFileData(dto.getFileData().getBytes());
        }catch (Exception e){

        }

        return userRepository.save(user);
    }

    // Handles user updates
    public User updateUser(User user) {
        return userRepository.findById(user.getId())
                .map(existingUser -> {
                    existingUser.setName(user.getName());
                    existingUser.setEmail(user.getEmail());
                    existingUser.setRole(user.getRole());
                    return userRepository.save(existingUser);
                }).orElseThrow(() -> new RuntimeException("User not found with id: " + user.getId()));
    }
    //Handles updating user details and file
    public User updateUserWithFile(Long id, String name, String email, String role, MultipartFile file) throws IOException{
        return  userRepository.findById(id)
                .map(existingUser ->{
                    existingUser.setName(name);
                    existingUser.setEmail(email);
                    existingUser.setRole(role);

                    if (file != null && !file.isEmpty()){
                        try {
                            existingUser.setFileData(file.getBytes());
                            existingUser.setFileName(file.getOriginalFilename());
                        } catch (IOException e) {
                            throw new RuntimeException("Failed to process file", e);
                        }
                    }
                    return userRepository.save(existingUser);
                }).orElseThrow(() -> new RuntimeException("User not found with id:" +id));
    }
    // Handles file uploads
    public void saveUserWithFile(String name, String email, String role, MultipartFile file) throws IOException {
        User user = new User();
        user.setName(name);
        user.setEmail(email);
        user.setRole(role);

        if (file != null && !file.isEmpty()) {
            user.setFileData(file.getBytes());
            user.setFileName(file.getOriginalFilename());
        }

        userRepository.save(user);
    }

    public void deleteUser(Long id) {
        userRepository.deleteById(id);
    }
}