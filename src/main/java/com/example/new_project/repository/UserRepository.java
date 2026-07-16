package com.example.new_project.repository;

import com.example.new_project.model.User;
import org.springframework.data.jpa.repository.JpaRepository; // THIS IS THE MISSING IMPORT
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {
    // By extending JpaRepository, you automatically get
    // findById, findAll, save, and deleteById without writing them!
}