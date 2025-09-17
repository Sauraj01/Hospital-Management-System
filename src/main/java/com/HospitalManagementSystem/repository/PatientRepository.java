package com.HospitalManagementSystem.repository;

import com.HospitalManagementSystem.Entity.Patient;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PatientRepository extends JpaRepository<Patient, Long> {
}
