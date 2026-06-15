package com.hospitalmanagement.hospitalApp.Controller;

import com.hospitalmanagement.hospitalApp.Entity.Appointment;

import com.hospitalmanagement.hospitalApp.Service.AppointmentService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/appointment")
public class AppointmentController {


    private AppointmentService service;


    public AppointmentController(AppointmentService service) {
        this.service = service;
    }

    @GetMapping
    public List<Appointment> getAllAppointment(){

        return service.getAllAppointment();
    }
    @GetMapping("/{id}")
    public Appointment getAppointment(@PathVariable Long id){
        return service.getAppointment(id);
    }
    @PostMapping
    public Appointment saveAppointment( @RequestParam Long pId,
                                        @RequestParam Long dId,
                                        @RequestBody Appointment appointment){

        return service.saveAppointment(pId,dId,appointment);
    }
    @PutMapping("/{id}")
    public Appointment updateAppointment(@PathVariable long id,@RequestBody Appointment appointment){
        return service.updateAppointment(id,appointment);
    }
    @DeleteMapping("/{id}")
    public void deleteAppointment(@PathVariable long id){
        service.deleteAppointment(id);
    }









}
