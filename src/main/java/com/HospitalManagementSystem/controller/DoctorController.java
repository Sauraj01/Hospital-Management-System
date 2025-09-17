package com.HospitalManagementSystem.controller;

import com.HospitalManagementSystem.Entity.Doctor;
import com.HospitalManagementSystem.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/doctors")
public class DoctorController {


    @Autowired
    private DoctorService doctorService;

    @GetMapping
    public List<Doctor> getAllDoctor(){
        System.out.println("Fetching patient details");
        return doctorService.getAllDoctor();
    }

    @PostMapping("/add")
    public Doctor createDoctor(@RequestBody Doctor doctor){
        System.out.println("Creating doctor");
        return doctorService.createDoctor(doctor);
    }

    @GetMapping("/{id}")
    public Doctor getDoctorById(@PathVariable Long id){
        System.out.println("Fetching By Id");
        return doctorService.getDoctorById(id);
    }

    @PutMapping("/{id}")
    public void updateDoctor(@PathVariable Long id, @RequestBody Doctor doctor){
        System.out.println("Update Doctor details");
        doctorService.updateDoctor(id,doctor);
    }

    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable Long id){
        System.out.println("Delete Doctor details");
        doctorService.deleteDoctor(id);
    }
}
