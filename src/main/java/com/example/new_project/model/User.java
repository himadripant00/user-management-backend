package com.example.new_project.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Entity
@Data // This automatically generates Getters, Setters, toString, etc.
@NoArgsConstructor // Generates the default constructor
@AllArgsConstructor // Generates the constructor with all fields
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String role;

    //@Lob
    //@Column(columnDefinition = "BYTEA") // Use "BLOB" if using MySQL
    //@ToString.Exclude
    private byte[] fileData;
    private String fileName;
}