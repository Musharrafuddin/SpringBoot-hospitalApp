package com.hospitalmanagement.hospitalApp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Prescription {

    @Id
    private int id;
    private String medicine;
    private String dosage;
    private String instruction;

    public Prescription() {
    }

    public Prescription(int id, String medicine, String dosage, String instruction, Patient patient) {
        this.id = id;
        this.medicine = medicine;
        this.dosage = dosage;
        this.instruction = instruction;
        this.patient = patient;
    }

    @ManyToOne
    @JoinColumn(name= "patient_id")
    private Patient patient;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getMedicine() {
        return medicine;
    }

    public void setMedicine(String medicine) {
        this.medicine = medicine;
    }

    public String getDosage() {
        return dosage;
    }

    public void setDosage(String dosage) {
        this.dosage = dosage;
    }

    public String getInstruction() {
        return instruction;
    }

    public void setInstruction(String instruction) {
        this.instruction = instruction;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    @Override
    public String toString() {
        return "Prescription{" +
                "id=" + id +
                ", medicine='" + medicine + '\'' +
                ", dosage='" + dosage + '\'' +
                ", instruction='" + instruction + '\'' +
                ", patient=" + patient +
                '}';
    }
}
