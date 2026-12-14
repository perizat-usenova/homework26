package movies;

import java.util.ArrayList;
import java.util.List;

public class MovieExactNameSearch implements MovieSearch{

    @Override
    public List<Movie> search(List<Movie> movies, String query) {
        String q = query.trim();
        List<Movie> result = new ArrayList<>();
        for (Movie m : movies){
            if (m.getName().equalsIgnoreCase(q)){
                result.add(m);
            }
        }
        return result;
    }
}
