package movies;

import java.util.Comparator;
import java.util.List;

public class MovieCollection {
    private final List<Movie> movies;

    public MovieCollection(List<Movie> movies) {
        this.movies = List.copyOf(movies);
    }

    public  List<Movie> getAll(){
        return movies;
    }

    public List<Movie> search (MovieSearch strategy, String query){
        return strategy.search(movies, query);
    }

    public List<Movie> sorted (Comparator<Movie> comparator){
        return MovieComparators.sortedCopy(movies, comparator);
    }
}
