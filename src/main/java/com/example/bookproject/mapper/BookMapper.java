package com.example.bookproject.mapper;

import com.example.bookproject.dto.BookNew;
import com.example.bookproject.dto.BookResponse;
import com.example.bookproject.model.Book;

public class BookMapper {

    public static Book toBook(BookNew request) {
        return new Book(
                request.getTitle(),
                request.getIsbn(),
                request.getPublishYear(),
                request.getTotalCopies()
        );
    }

    public static BookResponse toResponse(Book book) {
        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setIsbn(book.getIsbn());
        response.setPublishYear(book.getPublishYear());
        response.setTotalCopies(book.getTotalCopies());
        response.setAvailableCopies(book.getAvailableCopies());
        return response;
    }
}
