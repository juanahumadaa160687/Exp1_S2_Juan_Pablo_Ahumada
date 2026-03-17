package com.movies.movies_app.controllers;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.RestController;

import com.movies.movies_app.entities.Movie;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;




@RestController
public class MovieController {

    private List<Movie> movies = new ArrayList<>();
    
    public MovieController() {
        movies.add(new Movie(1, "The Shawshank Redemption", 1994, "Frank Darabont", "Drama", "Two imprisoned men bond over a number of years, finding solace and eventual redemption through acts of common decency."));
        movies.add(new Movie(2, "The Godfather", 1972, "Francis Ford Coppola", "Crime", "The aging patriarch of an organized crime dynasty transfers control of his clandestine empire to his reluctant son."));
        movies.add(new Movie(3, "The Dark Knight", 2008, "Christopher Nolan", "Action", "When the menace known as the Joker wreaks havoc and chaos on the people of Gotham, Batman must accept one of the greatest psychological and physical tests of his ability to fight injustice."));
        movies.add(new Movie(4, "Pulp Fiction", 1994, "Quentin Tarantino", "Crime", "The lives of two mob hitmen, a boxer, a gangster's wife, and a pair of diner bandits intertwine in four tales of violence and redemption."));
        movies.add(new Movie(5, "The Lord of the Rings: The Return of the King", 2003, "Peter Jackson", "Adventure", "Gandalf and Aragorn lead the World of Men against Sauron's army to draw his gaze from Frodo and Sam as they approach Mount Doom with the One Ring."));
        movies.add(new Movie(6, "Forrest Gump", 1994, "Robert Zemeckis", "Drama", "The presidencies of Kennedy and Johnson, the Vietnam War, the Watergate scandal and other historical events unfold from the perspective of an Alabama man with an IQ of 75, whose only desire is to be reunited with his childhood sweetheart."));
        movies.add(new Movie(7, "Inception", 2010, "Christopher Nolan", "Sci-Fi", "A thief who steals corporate secrets through the use of dream-sharing technology is given the inverse task of planting an idea into the mind of a C.E.O."));
        movies.add(new Movie(8, "The Matrix", 1999, "The Wachowskis", "Sci-Fi", "A computer hacker learns from mysterious rebels about the true nature of his reality and his role in the war against its controllers."));
        movies.add(new Movie(9, "Fight Club", 1999, "David Fincher", "Drama", "An insomniac office worker and a devil-may-care soap maker form an underground fight club that evolves into something much, much more."));
        movies.add(new Movie(10, "The Silence of the Lambs", 1991, "Jonathan Demme", "Thriller", "A young F.B.I. cadet must receive the help of an incarcerated and manipulative cannibal killer to help catch another serial killer, a madman who skins his victims."));
    }

    @GetMapping("/movies")
    public List<Movie> getAllMovies() {
        return movies;
    }

    @GetMapping("/movies/{id}")
    public Movie getMovie(@PathVariable int id) {
        for (Movie movie : movies) {
            if (movie.getId() == id) {
                return movie;
            }
        } 
        return null;
    }
    
    
    
}
