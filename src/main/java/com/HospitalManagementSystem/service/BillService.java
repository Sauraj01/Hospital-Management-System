package com.HospitalManagementSystem.service;

import com.HospitalManagementSystem.Entity.Bill;
import com.HospitalManagementSystem.Entity.Patient;
import com.HospitalManagementSystem.repository.BillRepository;
import com.HospitalManagementSystem.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Optional;

@Service
public class BillService {

    @Autowired
    private BillRepository billRepository;

    @Autowired
    private PatientRepository patientRepository;


    public Bill createBill(Bill bill) {
        Long patientId = bill.getPatient().getId();
        Patient patient = patientRepository.findById(patientId)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));


        bill.setPatient(patient); // set full patient object
        return billRepository.save(bill);
    }

    public List<Bill> getAllBill(){
        return billRepository.findAll();
    }

    public void deleteBill(Long id){
        billRepository.deleteById(id);
    }

    public Optional<Bill> getById(long id) {
        return billRepository.findById(id);
    }

    public Bill updateBill(Long id, Bill billDetails) {
        Bill existingBill = billRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Bill not found"));

        existingBill.setAmount(billDetails.getAmount());
        existingBill.setBillDate(billDetails.getBillDate());

        // Update patient if needed
//        if (billDetails.getPatient() != null) {
//            Long patientId = billDetails.getPatient().getId();
//            Patient patient = patientRepository.findById(patientId)
//                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Patient not found"));
//            existingBill.setPatient(patient);
//        }

        return billRepository.save(existingBill);
    }

}
