package com.hospitalmanagement.hospitalApp.Service;

import com.hospitalmanagement.hospitalApp.Entity.Patient;
import com.hospitalmanagement.hospitalApp.Repository.PatientRepository;
import org.springframework.stereotype.Service;


import java.util.List;

@Service
public class PatientService {

    private PatientRepository repository;

    public PatientService(PatientRepository repository) {
        this.repository = repository;
    }
    public List<Patient> getAllPatient(){
        return repository.findAll();
    }
    public Patient getPatient(Long id){
        return repository.findById(id).orElse(null);
    }
    public Patient savepatient(Patient patient){
        return repository.save(patient);
    }
    public Patient updatepatient(Long id,Patient updatedPatient){
        Patient existingPatient = repository.findById(id).orElse(null);
        if (existingPatient !=null){
            existingPatient.setName(updatedPatient.getName());
            existingPatient.setAge(updatedPatient.getAge());
            existingPatient.setGender(updatedPatient.getGender());
            existingPatient.setPhoneNo(updatedPatient.getPhoneNo());

        }
        return repository.save(existingPatient);

    }
    public void deletePatient(Long id){
         repository.deleteById(id);
    }
}
