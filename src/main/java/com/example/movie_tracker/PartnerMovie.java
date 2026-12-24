package com.example.movie_tracker;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@JsonIgnoreProperties(ignoreUnknown = true)
public class PartnerMovie {
    public Long id;
    public String title;
    public String director;
    public Integer year;
    public String genre;
    public boolean watched;
}