package com.hospitalmanagement.hospitalApp.Service;

import com.hospitalmanagement.hospitalApp.Entity.Appointment;

import com.hospitalmanagement.hospitalApp.Entity.Doctor;
import com.hospitalmanagement.hospitalApp.Entity.Patient;
import com.hospitalmanagement.hospitalApp.Repository.AppointmentRepository;
import com.hospitalmanagement.hospitalApp.Repository.DoctorRepository;
import com.hospitalmanagement.hospitalApp.Repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
public class AppointmentService {

    private AppointmentRepository repository;

    public AppointmentService(AppointmentRepository repository) {
        this.repository = repository;
    }
    @Autowired
    private DoctorRepository repositoryD;

    @Autowired
    private PatientRepository repositoryP;

    public List<Appointment> getAllAppointment(){
        return repository.findAll();
    }
    public Appointment getAppointment(Long id){
        return repository.findById(id).orElse(null);
    }
    public Appointment saveAppointment(Long pId,Long dId,Appointment appointment){
        Patient existingP = repositoryP.findById(pId).orElse(null);
        Doctor existingD = repositoryD.findById(dId).orElse(null);
        if (existingP ==null || existingD==null){
            throw new RuntimeException(" No patient or No doctor");
        }
        appointment.setPatient(existingP);
        appointment.setDoctor(existingD);
        return repository.save(appointment);
    }
    public Appointment updateAppointment(Long id,Appointment updatedAppointment){
        Appointment existingAppointment = repository.findById(id).orElse(null);
        if (existingAppointment !=null){
            existingAppointment.setDate(updatedAppointment.getDate());
            existingAppointment.setInvoice(updatedAppointment.getInvoice());
            existingAppointment.setPrescription(updatedAppointment.getPrescription());
        }
        return repository.save(existingAppointment);

    }
    public void deleteAppointment(Long id){
        repository.deleteById(id);
    }
}
