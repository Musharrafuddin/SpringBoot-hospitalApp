package com.hospitalmanagement.hospitalApp.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;

import java.util.List;

@Entity
public class Doctor {

    @Id
    private int id;
    private String name;
    private String specializaton;

    public Doctor() {
    }

    public Doctor(int id, String name, String specializaton) {
        this.id = id;
        this.name = name;
        this.specializaton = specializaton;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecializaton() {
        return specializaton;
    }

    public void setSpecializaton(String specializaton) {
        this.specializaton = specializaton;
    }

    @OneToMany(mappedBy = "doctor")
    private List<Appointment> appointments;

    @Override
    public String toString() {
        return "Doctor{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", specializaton='" + specializaton + '\'' +
                '}';
    }
}
