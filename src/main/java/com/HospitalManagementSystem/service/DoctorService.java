package com.HospitalManagementSystem.service;

import com.HospitalManagementSystem.Entity.Doctor;
import com.HospitalManagementSystem.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    @Autowired
    private DoctorRepository doctorRepository;

    public List<Doctor> getAllDoctor(){
        try {
            System.out.println("All Doctors");
            return doctorRepository.findAll();
        }catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }
        return null;
    }

    public Doctor createDoctor(Doctor doctor){
        try {
            System.out.println("New Doctor");
            doctorRepository.save(doctor);
            return doctor;
        }catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }
        return null;
    }

    public Doctor getDoctorById(Long id){
        try {
            System.out.println("Doctor");
            Optional<Doctor> doctor = doctorRepository.findById(id);
            return doctor.orElse(null);

        }catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }
        return null;
    }


    public Doctor updateDoctor(Long id, Doctor doctor){
        try {
            Optional<Doctor> existingDoctor = doctorRepository.findById(id);
            if (existingDoctor.isPresent()){
                Doctor dr = existingDoctor.get();
                dr.setName(doctor.getName());
                dr.setSpeciality(doctor.getSpeciality());
                doctorRepository.save(doctor);
                return doctor;
            }
        }catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }
        return null;
    }

    public void deleteDoctor(Long id){
        try {
            doctorRepository.deleteById(id);
        }catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }
    }



}
