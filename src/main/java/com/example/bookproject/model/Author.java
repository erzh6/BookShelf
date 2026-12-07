package com.example.bookproject.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "authors")
@Getter
@Setter

public class Author {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, length = 150, name = "full_name")

    private String fullName;

    @Column(name = "birth_year")
    private Integer birthYear;

    protected Author() {
    }

    public Author(String fullName, Integer birthYear) {
        this.fullName = fullName;
        this.birthYear = birthYear;
    }
}
