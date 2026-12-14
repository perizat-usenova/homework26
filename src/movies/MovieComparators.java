package movies;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public final class MovieComparators {

    public static final Comparator<Movie> BY_YEAR =
            Comparator.comparingInt(Movie::getYear);

    public static final Comparator<Movie> BY_NAME =
            Comparator.comparing(Movie::getName, String.CASE_INSENSITIVE_ORDER);

    public static final Comparator<Movie> BY_DIRECTOR =
            Comparator.comparing(Movie::getDirectorName,String.CASE_INSENSITIVE_ORDER);

    private MovieComparators(){

    }

    public static List<Movie> sortedCopy (List<Movie> movies, Comparator<Movie> comparator){
       List<Movie> copy = new ArrayList<>(movies);
       copy.sort(comparator);
       return copy;
    }
}
