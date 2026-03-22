package com.example.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Book {

    @Id
    @GeneratedValue
    private int id;

    private String title;
    private double price;

    @ManyToMany(mappedBy = "books")
    private List<Author> authors = new ArrayList<>();

    @ManyToMany(mappedBy = "books")
    private List<Member> members = new ArrayList<>();

    // getters & setters
}