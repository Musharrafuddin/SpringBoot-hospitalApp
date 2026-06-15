package com.hospitalmanagement.hospitalApp.Entity;

import jakarta.persistence.*;

import java.time.LocalDate;

@Entity
public class Appointment {

  @Id
  private int id;
  private LocalDate date;

    public Appointment() {
    }

    @ManyToOne
    @JoinColumn(name= "patient_id")
    private Patient patient;

    @ManyToOne
    @JoinColumn(name= "doctor_id")
    private Doctor doctor;

    @OneToOne
    @JoinColumn(name="prescription_id")
    private Prescription prescription;

    @OneToOne
    @JoinColumn(name="invoice_id")
    private Invoice invoice;

  public Appointment(int id, LocalDate date, Patient patient, Doctor doctor, Prescription prescription, Invoice invoice) {
    this.id = id;
    this.date = date;
    this.patient = patient;
    this.doctor = doctor;
    this.prescription = prescription;
    this.invoice = invoice;
  }

  public int getId() {
    return id;
  }

  public void setId(int id) {
    this.id = id;
  }

  public LocalDate getDate() {
    return date;
  }

  public void setDate(LocalDate date) {
    this.date = date;
  }

  public Patient getPatient() {
    return patient;
  }

  public void setPatient(Patient patient) {
    this.patient = patient;
  }

  public Doctor getDoctor() {
    return doctor;
  }

  public void setDoctor(Doctor doctor) {
    this.doctor = doctor;
  }

  public Prescription getPrescription() {
    return prescription;
  }

  public void setPrescription(Prescription prescription) {
    this.prescription = prescription;
  }

  public Invoice getInvoice() {
    return invoice;
  }

  public void setInvoice(Invoice invoice) {
    this.invoice = invoice;
  }

  @Override
  public String toString() {
    return "Appointment{" +
            "id=" + id +
            ", date=" + date +
            ", patient=" + patient +
            ", doctor=" + doctor +
            ", prescription=" + prescription +
            ", invoice=" + invoice +
            '}';
  }
}

