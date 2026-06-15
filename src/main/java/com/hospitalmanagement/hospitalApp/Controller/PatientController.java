package com.hospitalmanagement.hospitalApp.Controller;

import com.hospitalmanagement.hospitalApp.Entity.Patient;
import com.hospitalmanagement.hospitalApp.Service.PatientService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient")
public class PatientController {

    private PatientService service;

    public PatientController(PatientService service) {
        this.service = service;
    }
    @GetMapping
    public List<Patient> getAllPatient(){
        return service.getAllPatient();
    }
    @GetMapping("/{id}")
    public Patient getPatient(@PathVariable Long id){
        return service.getPatient(id);
    }
    @PostMapping
    public Patient savePatient(@RequestBody Patient patient){
        return service.savepatient(patient);
    }
    @PutMapping("/{id}")
    public Patient updatePatient(@PathVariable long id,@RequestBody Patient patient){
        return service.updatepatient(id,patient);
    }
    @DeleteMapping("/{id}")
    public void deletePatent(@PathVariable long id){
        service.deletePatient(id);
    }
}
