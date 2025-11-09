package com.example.LeadManagementSystem2.Service;

import com.example.LeadManagementSystem2.Entity.EntityClass;
import jakarta.persistence.Entity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.LeadManagementSystem2.Repository.Repository;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceClass {

    @Autowired
    Repository repository;

    public EntityClass addEntity(EntityClass c1)
    {
        return repository.save(c1);
    }
    public List<EntityClass> getallEntity()
    {
        List <EntityClass> s1 = repository.findAll();
        return s1 ;
    }


    public void DeletebyId(int id) {
        repository.deleteById(id);

    }
}