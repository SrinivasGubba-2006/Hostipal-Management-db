package com.jpaandhibernate.example.hospital_managment_db.controller;

import com.jpaandhibernate.example.hospital_managment_db.model.Doctor;
import com.jpaandhibernate.example.hospital_managment_db.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/doctor/apis")
public class DoctorController {

    @Autowired
    DoctorService doctorService;

    // debugging - tracing the flow of the application(understanding line by line what is happening and all)

    //spring boot application - takes input in the form of JSON(javascript object notation)

    // @RequestBody - it is used to take input request from UI or postman and it is used for only complete class inputs

    @PostMapping("/save")
    public String saveDoctor(@RequestBody Doctor doctor){
        String response = doctorService.saveDoctor(doctor);
        return response;
    }
}
