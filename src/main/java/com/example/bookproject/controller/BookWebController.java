package com.example.bookproject.controller;

import com.example.bookproject.dto.BookNew;
import com.example.bookproject.dto.BookResponse;
import com.example.bookproject.exception.BusinessRuleException;
import com.example.bookproject.service.BookService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/books")
public class BookWebController {

    private final BookService bookService;

    public BookWebController(BookService bookService) {
        this.bookService = bookService;
    }

    // list of all books -> books.html
    @GetMapping
    public String showBookList(Model model) {
        model.addAttribute("books", bookService.getAll());
        return "books";
    }

    // empty form -> add-book.html
    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("book", new BookNew());
        return "add-book";
    }

    // form submit from add-book.html
    @PostMapping("/save")
    public String saveBook(@ModelAttribute("book") BookNew book, Model model) {
        try {
            bookService.create(book);
        } catch (BusinessRuleException e) {
            // ISBN already exists: show the form again with the message
            model.addAttribute("error", e.getMessage());
            return "add-book";
        }
        return "redirect:/ui/books";
    }

    // form with current data -> edit-book.html
    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        BookResponse current = bookService.getById(id);

        BookNew book = new BookNew();
        book.setTitle(current.getTitle());
        book.setIsbn(current.getIsbn());
        book.setPublishYear(current.getPublishYear());
        book.setTotalCopies(current.getTotalCopies());

        model.addAttribute("book", book);
        model.addAttribute("bookId", id);
        return "edit-book";
    }

    // form submit from edit-book.html
    @PostMapping("/update/{id}")
    public String updateBook(@PathVariable("id") Long id, @ModelAttribute("book") BookNew book, Model model) {
        try {
            bookService.update(id, book);
        } catch (BusinessRuleException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("bookId", id);
            return "edit-book";
        }
        return "redirect:/ui/books";
    }

    @GetMapping("/delete/{id}")
    public String deleteBook(@PathVariable("id") Long id) {
        bookService.delete(id);
        return "redirect:/ui/books";
    }
}
