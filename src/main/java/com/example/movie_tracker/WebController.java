package com.example.movie_tracker;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.WebDataBinder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@Controller
public class WebController {
    private final MovieRepository repo;
    private final PartnerService partner;

    public WebController(MovieRepository repo, PartnerService partner) {
        this.repo = repo;
        this.partner = partner;
    }

    @InitBinder
    public void initBinder(WebDataBinder binder) {
        binder.initDirectFieldAccess();
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("movies", repo.findAll());
        model.addAttribute("movie", new Movie());
        model.addAttribute("partnerBooks", partner.fetch());
        return "index";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        model.addAttribute("movies", repo.findAll());
        model.addAttribute("movie", repo.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND)));
        model.addAttribute("partnerBooks", partner.fetch());
        return "index";
    }

    @PostMapping("/save")
    public String save(@Valid @ModelAttribute("movie") Movie movie,
                       BindingResult result,
                       Model model) {
        if (result.hasErrors()) {
            model.addAttribute("errors", result.getAllErrors());
            model.addAttribute("movies", repo.findAll());
            model.addAttribute("partnerBooks", partner.fetch());
            return "index";
        }
        repo.save(movie);
        return "redirect:/";
    }

    @PostMapping("/delete/{id}")
    public String delete(@PathVariable Long id) {
        repo.deleteById(id);
        return "redirect:/";
    }
}