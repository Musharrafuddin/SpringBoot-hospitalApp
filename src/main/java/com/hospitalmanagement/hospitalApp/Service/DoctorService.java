package com.hospitalmanagement.hospitalApp.Service;
import com.hospitalmanagement.hospitalApp.Entity.Doctor;
import com.hospitalmanagement.hospitalApp.Repository.DoctorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class DoctorService {

    private DoctorRepository repository;

    public DoctorService(DoctorRepository repository) {
        this.repository = repository;
    }
    public List<Doctor> getAllDoctor(){
        return repository.findAll();
    }
    public Doctor getDoctor(Long id){
        return repository.findById(id).orElse(null);
    }
    public Doctor saveDoctor(Doctor doctor){
        return repository.save(doctor);
    }
    public Doctor updateDoctor(Long id,Doctor updatedDoctor){
        Doctor existingDoctor = repository.findById(id).orElse(null);
        if (existingDoctor !=null){
            existingDoctor.setName(updatedDoctor.getName());
            existingDoctor.setSpecializaton(updatedDoctor.getSpecializaton());

        }
        return repository.save(existingDoctor);

    }
    public void deleteDoctor(Long id){
        repository.deleteById(id);
    }
}
