package com.HospitalManagementSystem.service;

import com.HospitalManagementSystem.Entity.Patient;
import com.HospitalManagementSystem.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {


    @Autowired
    private PatientRepository patientRepository;

    public List<Patient> getAllPatient(){
        try {
            System.out.println("All patient");
            return patientRepository.findAll();
        }catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }
        return null;
    }

    public Patient getPatientById(Long id){
        try {
            Optional<Patient> patient = patientRepository.findById(id);
            return patient.orElse(null);
        }catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }
        return null;
    }

    public Patient createPatient(Patient patient){
        try {
            patientRepository.save(patient);
            return patient;
        }catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }
        return null;
    }

    public void deletePatient(Long id){
        try {
            patientRepository.deleteById(id);
        }catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }
    }


    public Patient updatePatient(Long id, Patient patient){
        try {
            Optional<Patient> existingPatient = patientRepository.findById(id);
            if (existingPatient.isPresent()){
                Patient pt = existingPatient.get();
                pt.setName(patient.getName());
                pt.setAge(patient.getAge());
                pt.setGender(patient.getGender());
                patientRepository.save(pt);
                return pt;
            }else {
                System.out.println("Patient not here!!!");
            }
        }catch (Exception e){
            System.out.println("Error" + e.getMessage());
        }
        return patient;
    }

}
