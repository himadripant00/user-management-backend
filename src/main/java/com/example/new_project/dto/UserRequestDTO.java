package com.example.new_project.dto;

import lombok.Data;
import org.springframework.web.multipart.MultipartFile;

@Data
public class UserRequestDTO {
    private String name;
    private String email;
    private String role;
    private MultipartFile fileData;
    private String fileName;

}