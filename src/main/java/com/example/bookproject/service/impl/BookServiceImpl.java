package com.example.bookproject.service.impl;

import com.example.bookproject.dto.BookNew;
import com.example.bookproject.dto.BookResponse;
import com.example.bookproject.exception.BusinessRuleException;
import com.example.bookproject.exception.NotFoundException;
import com.example.bookproject.mapper.BookMapper;
import com.example.bookproject.model.Book;
import com.example.bookproject.repo.BookRepository;
import com.example.bookproject.service.BookService;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class BookServiceImpl implements BookService {

    private final BookRepository bookRepository;

    public BookServiceImpl(BookRepository bookRepository) {
        this.bookRepository = bookRepository;
    }

    @Override
    public List<BookResponse> getAll() {
        List<Book> books = bookRepository.findAll();
        List<BookResponse> result = new ArrayList<>();
        for (Book book : books) {
            result.add(BookMapper.toResponse(book));
        }
        return result;
    }
//
//    public List<BookResponse> getByAuthor(){
//        List<Book> books = bookRepository.find
//    }
    @Override
    public BookResponse getById(Long id) {
        Book book = findBook(id);
        return BookMapper.toResponse(book);
    }

    @Override
    public BookResponse create(BookNew request) {
        if (bookRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessRuleException("Book with ISBN " + request.getIsbn() + " already exists");
        }

        Book book = BookMapper.toBook(request);
        Book saved = bookRepository.save(book);
        return BookMapper.toResponse(saved);
    }

    @Override
    public BookResponse update(Long id, BookNew request) {
        Book book = findBook(id);

        boolean isbnChanged = !book.getIsbn().equals(request.getIsbn());
        if (isbnChanged && bookRepository.existsByIsbn(request.getIsbn())) {
            throw new BusinessRuleException("Book with ISBN " + request.getIsbn() + " already exists");
        }
        book.setTitle(request.getTitle());
        book.setIsbn(request.getIsbn());
        book.setPublishYear(request.getPublishYear());
        book.setTotalCopies(request.getTotalCopies());
        book.setAvailableCopies(request.getTotalCopies());
        Book saved = bookRepository.save(book);
        return BookMapper.toResponse(saved);
    }

    @Override
    public void delete(Long id) {
        Book book = findBook(id);
        bookRepository.delete(book);
    }

    private Book findBook(Long id) {
        Book book = bookRepository.findById(id).orElse(null);
        if (book == null) {
            throw new NotFoundException("Book", id);
        }
        return book;
    }
}
