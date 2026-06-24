package com.jpaandhibernate.example.hospital_managment_db.repositary;

import com.jpaandhibernate.example.hospital_managment_db.model.Doctor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
//import com.jpaandhibernate.example.hospital_management_db.model.Doctor;

@Repository //it performs the database operations and it is the data layer
public interface DoctorRepository extends JpaRepository<Doctor , Integer> {

}