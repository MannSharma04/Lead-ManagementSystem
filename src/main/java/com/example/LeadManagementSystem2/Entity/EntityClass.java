package com.example.LeadManagementSystem2.Entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jdk.jfr.DataAmount;
import lombok.Data;

@Entity
@Data
@Table(name="Entity")
public class EntityClass {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int Id;
    private String Name;
    private String phone;
    @Email(message = "enter valid email")
    private String gmail;
    private String photourl;
}
