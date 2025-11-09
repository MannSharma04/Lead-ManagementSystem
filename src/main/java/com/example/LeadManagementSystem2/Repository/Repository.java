package com.example.LeadManagementSystem2.Repository;

import com.example.LeadManagementSystem2.Entity.EntityClass;
import jakarta.persistence.Id;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface Repository extends JpaRepository<EntityClass, Integer> {
}
