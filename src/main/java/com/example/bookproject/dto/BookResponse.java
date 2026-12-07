package com.example.bookproject.dto;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BookResponse {
    private Long id;
    private String title;
    private String isbn;
    private Integer publishYear;
    private int totalCopies;
    private int availableCopies;
}
