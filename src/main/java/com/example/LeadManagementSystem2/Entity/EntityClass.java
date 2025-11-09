package com.example.LeadManagementSystem2.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jdk.jfr.DataAmount;
import lombok.Data;

@Entity
@Data
public class EntityClass {
    @Id
    private int Id;
    private String Name;
    private String phone;
    private String gmail;
}
