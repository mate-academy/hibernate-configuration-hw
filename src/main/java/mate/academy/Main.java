package mate.academy;

import mate.academy.lib.Injector;
import mate.academy.model.Movie;
import mate.academy.service.MovieService;

public class Main {
    public static void main(String[] args) {

        Injector injector = Injector.getInstance("mate.academy");
        MovieService movieService = (MovieService) injector.getInstance(MovieService.class);

        Movie movie = new Movie();
        movie.setTitle("Home alone");
        movie.setDescription("Comedy");

        Movie savedMovie = movieService.add(movie);
        System.out.println(savedMovie + " added to catalogue");

        Movie getMovie = movieService.get(savedMovie.getId());
        System.out.println("Chosen movie: " + getMovie);
    }
}
