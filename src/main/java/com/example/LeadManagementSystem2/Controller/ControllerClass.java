package com.example.LeadManagementSystem2.Controller;

import com.example.LeadManagementSystem2.Entity.EntityClass;
import com.example.LeadManagementSystem2.Service.ServiceClass;
import org.springframework.beans.factory.annotation.*;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;
import jakarta.persistence.*;

import java.util.List;

@RestController
public class ControllerClass {

    @Autowired
    private ServiceClass service;

    @GetMapping
    public List<EntityClass> getallEntity()
    {
        return service.getallEntity();
    }

    @PostMapping("/createstudent")
    public ResponseEntity<EntityClass> addEntity(@RequestBody EntityClass c1)
    {
        c1 = service.addEntity(c1);

        return new ResponseEntity< >(c1, HttpStatus.CREATED);
    }

    @PutMapping
    public ResponseEntity<EntityClass> updateEntity(@PathVariable(value = "Id") int Id, @RequestBody EntityClass newEntity) {

        EntityClass updateEntity = new EntityClass() ;
        updateEntity.setPhone(newEntity.getPhone());
        updateEntity.setName(newEntity.getName());
        updateEntity.setGmail(newEntity.getGmail());
        return new ResponseEntity<>(updateEntity, HttpStatus.CREATED);
    }
    @DeleteMapping
    public void DeleteEntity(@PathVariable(value = "Id")int id , @RequestBody EntityClass deleteEntity)
    {
        service.DeletebyId(id);
    }

}
