package movies;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Movie {

    private String name;
    private int year;
    private String description;
    private Director director;
    private List<Actor> cast;

    public String getName() {
        return name == null ? "" : name.trim();
    }

    public int getYear() {
        return year;
    }

    public String getDescription() {
        return description == null ? "" : description.trim();
    }

    public Director getDirector() {
        return director;
    }

    public String getDirectorName() {
        return director == null ? "" : director.getFullName();
    }

    public List<Actor> getCast() {
        return cast == null ? Collections.<Actor>emptyList() : Collections.unmodifiableList(cast);
    }

    @Override
    public String toString() {
        List<String> actors = new ArrayList<>();
        for (Actor actor :getCast()){
            actors.add (actor.toString());
        }
        return getName() + " (" + year + ") " + getDescription() + " \n  Режиссер: " + getDirectorName()
        + "\n  В ролях: " + (actors.isEmpty() ? "-" : String.join(", " , actors));
    }
}
