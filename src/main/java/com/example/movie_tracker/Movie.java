package com.example.movie_tracker;
import jakarta.persistence.*;

@Entity
public class Movie {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String title;
    public String director;
    public Integer year;
    public String genre;
    public boolean watched;
}