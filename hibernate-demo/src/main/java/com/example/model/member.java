package com.example.model;

import jakarta.persistence.*;
import java.util.*;

@Entity
public class Member {

    @Id
    @GeneratedValue
    private int id;

    private String name;

    @ManyToMany
    private List<Book> books = new ArrayList<>();
}