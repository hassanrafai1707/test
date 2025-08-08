package com.example.demo.Repository;

import com.example.demo.Domain.User;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;

public interface UserRepository extends JpaRepository<User,Id> {
     public String findByEmail (String userEmail);
     public Boolean existByEmail(String userEmail);
}