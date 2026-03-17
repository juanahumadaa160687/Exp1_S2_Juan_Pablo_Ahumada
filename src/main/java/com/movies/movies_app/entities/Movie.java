package com.movies.movies_app.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor

public class Movie {

    private int id;
    private String title;
    private int year;
    private String director;
    private String genre;
    private String synopsis;

}
