package movies;

import java.util.List;

public interface MovieSearch {
    List<Movie> search (List<Movie> movies, String query);

}
