package com.example.bookproject.controller;

import com.example.bookproject.dto.AuthorRequest;
import com.example.bookproject.dto.AuthorResponse;
import com.example.bookproject.service.AuthorService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/authors")
public class AuthorWebController {

    private final AuthorService authorService;

    public AuthorWebController(AuthorService authorService) {
        this.authorService = authorService;
    }

    @GetMapping
    public String showAuthorList(Model model) {
        model.addAttribute("authors", authorService.getAll());
        return "authors";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("author", new AuthorRequest());
        return "add-author";
    }

    @PostMapping("/save")
    public String saveAuthor(@ModelAttribute("author") AuthorRequest author) {
        authorService.create(author);
        return "redirect:/ui/authors";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        AuthorResponse current = authorService.getById(id);

        AuthorRequest author = new AuthorRequest();
        author.setFullName(current.getFullName());
        author.setBirthYear(current.getBirthYear());

        model.addAttribute("author", author);
        model.addAttribute("authorId", id);
        return "edit-author";
    }

    @PostMapping("/update/{id}")
    public String updateAuthor(@PathVariable("id") Long id, @ModelAttribute("author") AuthorRequest author) {
        authorService.update(id, author);
        return "redirect:/ui/authors";
    }

    @GetMapping("/delete/{id}")
    public String deleteAuthor(@PathVariable("id") Long id) {
        authorService.delete(id);
        return "redirect:/ui/authors";
    }
}
