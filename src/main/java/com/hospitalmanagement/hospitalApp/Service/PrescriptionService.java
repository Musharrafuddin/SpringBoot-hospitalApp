package com.hospitalmanagement.hospitalApp.Service;

import com.hospitalmanagement.hospitalApp.Entity.Patient;
import com.hospitalmanagement.hospitalApp.Entity.Prescription;
import com.hospitalmanagement.hospitalApp.Repository.PatientRepository;
import com.hospitalmanagement.hospitalApp.Repository.PrescriptionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import java.util.List;
@Service
public class PrescriptionService {

    private PrescriptionRepository repository;
    @Autowired
    private PatientRepository repositoryP;
    public PrescriptionService(PrescriptionRepository repository) {
        this.repository = repository;
    }
    public List<Prescription> getAllPrescription(){
        return repository.findAll();
    }
    public Prescription getPrescription (Long id){
        return repository.findById(id).orElse(null);
    }
    public Prescription savePrescription(Long pId, Prescription prescription){
        Patient existingP = repositoryP.findById(pId).orElse(null);
        if (existingP ==null ){
            throw new RuntimeException(" No patient ");
        }
        prescription.setPatient(existingP);
        return repository.save(prescription);
    }
    public Prescription updatePrescription(Long id, Prescription updatedPrescription){
        Prescription existingPrescription = repository.findById(id).orElse(null);
        if (existingPrescription!=null){
            existingPrescription.setMedicine(updatedPrescription.getMedicine());
            existingPrescription.setDosage(updatedPrescription.getDosage());
            existingPrescription.setInstruction(updatedPrescription.getInstruction());
        }
        return repository.save(existingPrescription);

    }
    public void deletePrescription(Long id){
        repository.deleteById(id);
}
}



