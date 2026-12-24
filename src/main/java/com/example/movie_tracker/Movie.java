package com.example.movie_tracker;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;

@Entity
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;

    @NotBlank(message = "Title is required")
    @Size(max = 255, message = "Title is too long")
    public String title;

    @Size(max = 255, message = "Director is too long")
    public String director;

    @Min(value = 1888, message = "Year must be 1888 or later")
    @Max(value = 2100, message = "Year must be 2100 or earlier")
    public Integer year;

    @Size(max = 255, message = "Genre is too long")
    public String genre;

    public boolean watched;
}