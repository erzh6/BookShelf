package com.example.bookproject.controller;

import com.example.bookproject.dto.GenreRequest;
import com.example.bookproject.dto.GenreResponse;
import com.example.bookproject.exception.BusinessRuleException;
import com.example.bookproject.service.GenreService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/ui/genres")
public class GenreWebController {

    private final GenreService genreService;

    public GenreWebController(GenreService genreService) {
        this.genreService = genreService;
    }

    @GetMapping
    public String showGenreList(Model model) {
        model.addAttribute("genres", genreService.getAll());
        return "genres";
    }

    @GetMapping("/new")
    public String showAddForm(Model model) {
        model.addAttribute("genre", new GenreRequest());
        return "add-genre";
    }

    @PostMapping("/save")
    public String saveGenre(@ModelAttribute("genre") GenreRequest genre, Model model) {
        try {
            genreService.create(genre);
        } catch (BusinessRuleException e) {
            // genre name already exists
            model.addAttribute("error", e.getMessage());
            return "add-genre";
        }
        return "redirect:/ui/genres";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        GenreResponse current = genreService.getById(id);

        GenreRequest genre = new GenreRequest();
        genre.setName(current.getName());

        model.addAttribute("genre", genre);
        model.addAttribute("genreId", id);
        return "edit-genre";
    }

    @PostMapping("/update/{id}")
    public String updateGenre(@PathVariable("id") Long id, @ModelAttribute("genre") GenreRequest genre, Model model) {
        try {
            genreService.update(id, genre);
        } catch (BusinessRuleException e) {
            model.addAttribute("error", e.getMessage());
            model.addAttribute("genreId", id);
            return "edit-genre";
        }
        return "redirect:/ui/genres";
    }

    @GetMapping("/delete/{id}")
    public String deleteGenre(@PathVariable("id") Long id) {
        genreService.delete(id);
        return "redirect:/ui/genres";
    }
}
