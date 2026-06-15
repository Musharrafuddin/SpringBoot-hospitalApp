package com.hospitalmanagement.hospitalApp.Controller;


import com.hospitalmanagement.hospitalApp.Entity.Prescription;

import com.hospitalmanagement.hospitalApp.Service.PrescriptionService;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/prescription")
public class PrescriptionController {
    private PrescriptionService service;

    public PrescriptionController(PrescriptionService service) {
        this.service = service;
    }
    @GetMapping
    public List<Prescription> getAllPrescription(){
        return service.getAllPrescription();
    }
    @GetMapping("/{id}")
    public Prescription getPrescription(@PathVariable Long id){
        return service.getPrescription(id);
    }
    @PostMapping
    public Prescription savePrescription(@RequestParam Long pId, @RequestBody Prescription prescription){
        return service.savePrescription(pId,prescription);
    }
    @PutMapping("/{id}")
    public Prescription updatePrescription(@PathVariable long id, @RequestBody Prescription prescription){
        return service.updatePrescription(id,prescription);
    }
    @DeleteMapping("/{id}")
    public void deletePrescription(@PathVariable long id){
        service.deletePrescription(id);
    }
}
