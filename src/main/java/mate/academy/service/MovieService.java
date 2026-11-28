package mate.academy.service;

import mate.academy.lib.Inject;
import mate.academy.model.Movie;

public interface MovieService {

    @Inject
    Movie add(Movie movie);

    Movie get(Long id);
}
