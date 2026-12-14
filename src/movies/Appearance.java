package movies;

public class Appearance {
    private final Movie movie;
    private final Actor actor;

    public Appearance(Movie movie, Actor actor) {
        this.movie = movie;
        this.actor = actor;
    }

    public Movie getMovie() {
        return movie;
    }

    public String getActorName(){
        return actor.getFullName();
    }

    public String getRole(){
        return actor.getRole();
    }

    @Override
    public String toString() {
        return movie.getName() + " (" + movie.getYear() + ") — " + actor.getRole();
    }
}
