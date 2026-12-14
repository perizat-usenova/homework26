package movies;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MoviePartialNameSearch implements MovieSearch {

    @Override
    public List<Movie> search(List<Movie> movies, String query) {
       String q = query.trim().toLowerCase();
       List<Movie> result = new ArrayList<>();
       for (Movie m : movies){
           if (m.getName().toLowerCase().contains(q)){
               result.add(m);
           }
       }
       return result;
    }
}
