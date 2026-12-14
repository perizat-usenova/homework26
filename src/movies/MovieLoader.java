package movies;

import com.google.gson.Gson;

import java.io.IOException;
import java.io.Reader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;

public class MovieLoader {

    public List<Movie> load(String path) throws IOException{
        try (Reader reader = Files.newBufferedReader(Paths.get(path), StandardCharsets.UTF_8)) {
            MoviesData data = new Gson().fromJson(reader, MoviesData.class);
            return data == null ? List.of() : data.getMovies();
        }
    }
}
