package com.hospitalmanagement.hospitalApp.Controller;

import com.hospitalmanagement.hospitalApp.Entity.Doctor;

import com.hospitalmanagement.hospitalApp.Service.DoctorService;

import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/doctor")
public class DoctorController {
    private DoctorService service;

    public DoctorController(DoctorService service) {
        this.service = service;
    }
    @GetMapping
    public List<Doctor> getAllDoctor(){
        return service.getAllDoctor();
    }
    @GetMapping("/{id}")
    public Doctor getDoctor(@PathVariable Long id){
        return service.getDoctor(id);
    }
    @PostMapping
    public Doctor savePatient(@RequestBody Doctor doctor){
        return service.saveDoctor(doctor);
    }
    @PutMapping("/{id}")
    public Doctor updateDoctor(@PathVariable long id,@RequestBody Doctor doctor){
        return service.updateDoctor(id,doctor);
    }
    @DeleteMapping("/{id}")
    public void deleteDoctor(@PathVariable long id){
        service.deleteDoctor(id);
    }
}
