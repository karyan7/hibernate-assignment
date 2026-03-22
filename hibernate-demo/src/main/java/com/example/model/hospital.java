package com.example.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Doctor {
    @Id @GeneratedValue
    private int id;
    private String name;

    @OneToMany(mappedBy="doctor")
    private List<Appointment> appointments = new ArrayList<>();
}

@Entity
public class Patient {
    @Id @GeneratedValue
    private int id;
    private String name;

    @OneToMany(mappedBy="patient")
    private List<Appointment> appointments = new ArrayList<>();
}

@Entity
public class Appointment {
    @Id @GeneratedValue
    private int id;
    private String date;

    @ManyToOne
    private Doctor doctor;

    @ManyToOne
    private Patient patient;
}