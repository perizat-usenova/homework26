package movies;

import java.util.List;

public class MoviesData {

    private List<Movie> movies;

    public List<Movie> getMovies(){
        return movies == null ? List.of() : movies;
    }
}
