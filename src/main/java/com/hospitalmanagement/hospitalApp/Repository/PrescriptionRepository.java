package com.hospitalmanagement.hospitalApp.Repository;

import com.hospitalmanagement.hospitalApp.Entity.Prescription;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PrescriptionRepository extends JpaRepository<Prescription, Long> {
}
