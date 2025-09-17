package com.HospitalManagementSystem.controller;

import com.HospitalManagementSystem.Entity.Bill;
import com.HospitalManagementSystem.service.BillService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/bill")
public class BillController {

    @Autowired
    private BillService billService;

    @PostMapping("/create")
    public Bill createBill(@RequestBody Bill bill){
        return billService.createBill(bill);
    }

    @GetMapping("/all")
    public List<Bill> getAllBills(){
        return billService.getAllBill();
    }

    @GetMapping("/{id}")
    public Optional<Bill> billById(@PathVariable long id){
        return billService.getById(id);
    }

    @DeleteMapping("/delete/{id}")
    public void deleteById(@PathVariable Long id){
        billService.deleteBill(id);
    }

    @PutMapping("/update/{id}")
    public Bill updateBill(@PathVariable Long id, @RequestBody Bill billDetails) {
        return billService.updateBill(id, billDetails);
    }

}
