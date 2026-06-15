package com.hospitalmanagement.hospitalApp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Invoice {

    @Id
    private int id;
    private double amount;
    private String paymentStatus;

    public Invoice() {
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

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPaymentStatus() {
        return paymentStatus;
    }

    public void setPaymentStatus(String paymentStatus) {
        this.paymentStatus = paymentStatus;
    }

    public Patient getPatient() {
        return patient;
    }

    public void setPatient(Patient patient) {
        this.patient = patient;
    }

    public Invoice(int id, double amount, String paymentStatus, Patient patient) {
        this.id = id;
        this.amount = amount;
        this.paymentStatus = paymentStatus;
        this.patient = patient;

    }

    @Override
    public String toString() {
        return "Invoice{" +
                "id=" + id +
                ", amount=" + amount +
                ", paymentStatus='" + paymentStatus + '\'' +
                ", patient=" + patient +
                '}';
    }
}

