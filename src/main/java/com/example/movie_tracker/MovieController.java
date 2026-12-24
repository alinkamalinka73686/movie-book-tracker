
package com.example.movie_tracker;

import java.util.List;
import java.util.Map;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/movies")
public class MovieController {

    private final MovieRepository repo;
    private final BookService bookService;

    public MovieController(MovieRepository repo, BookService bookService) {
        this.repo = repo;
        this.bookService = bookService;
    }

    @GetMapping
    public List<Movie> all() {
        return repo.findAll();
    }

    @GetMapping("/{id}")
    public Movie one(@PathVariable Long id) {
        return repo.findById(id)
                .orElseThrow(() ->
                        new ResponseStatusException(HttpStatus.NOT_FOUND));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Movie create(@Valid @RequestBody Movie movie) {
        movie.id = null;
        return repo.save(movie);
    }

    @PutMapping("/{id}")
    public Movie update(@PathVariable Long id, @Valid @RequestBody Movie movie) {
        one(id);
        movie.id = id;
        return repo.save(movie);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        one(id);
        repo.deleteById(id);
    }

    @GetMapping("/partner-books")
    public List<Map<String, Object>> partnerBooks() {
        return bookService.getBooks();
    }
}
