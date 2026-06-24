package com.jpaandhibernate.example.hospital_managment_db.service;

import com.jpaandhibernate.example.hospital_managment_db.model.Doctor;
import com.jpaandhibernate.example.hospital_managment_db.repositary.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service // it contains the business logic
public class DoctorService {

    @Autowired
    DoctorRepository doctorRepository;

    public String saveDoctor(Doctor doctor){
        doctorRepository.save(doctor);
        return "Doctor saved successfully!!!";
    }
}
