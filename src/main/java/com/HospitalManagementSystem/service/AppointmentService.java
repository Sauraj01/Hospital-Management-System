package com.HospitalManagementSystem.service;

import com.HospitalManagementSystem.Entity.Appointment;
import com.HospitalManagementSystem.Entity.Doctor;
import com.HospitalManagementSystem.Entity.Patient;
import com.HospitalManagementSystem.repository.AppointmentRepository;
import com.HospitalManagementSystem.repository.DoctorRepository;
import com.HospitalManagementSystem.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class AppointmentService {

    @Autowired
    private AppointmentRepository appRepo;

    @Autowired
    private PatientRepository patientRepository;

    @Autowired
    private DoctorRepository doctorRepository;

    public Appointment bookAppointment(Appointment appointment) {
        Long patientId = appointment.getPatient().getId();
        Long doctorId = appointment.getDoctor().getId();

        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new RuntimeException("Patient not found"));

        Doctor doctor = doctorRepository.findById(doctorId)
                .orElseThrow(() -> new RuntimeException("Doctor not found"));

        appointment.setPatient(patient);
        appointment.setDoctor(doctor);

        return appRepo.save(appointment);
    }

    public List<Appointment> getAllAppointment(){
        return appRepo.findAll();
    }

    public Optional<Appointment> getAppById(Long id){
        return appRepo.findById(id);
    }

    public void deleteById(long id){
        appRepo.deleteById(id);
    }

    public Appointment updateAppointment(Long id, Appointment appointmentDetails) {
        Appointment existingAppointment = appRepo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Appointment not found"));

        existingAppointment.setAppointmentTime(appointmentDetails.getAppointmentTime());

//        if (appointmentDetails.getDoctor() != null) {
//            Long doctorId = appointmentDetails.getDoctor().getId();
//            Doctor doctor = doctorRepository.findById(doctorId)
//                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Doctor not found"));
//            existingAppointment.setDoctor(doctor);
//        }
//
//        if (appointmentDetails.getPatient() != null) {
//            Long patientId = appointmentDetails.getPatient().getId();
//            Patient patient = patientRepository.findById(patientId)
//                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
//            existingAppointment.setPatient(patient);
//        }

        return appRepo.save(existingAppointment);
    }

}
