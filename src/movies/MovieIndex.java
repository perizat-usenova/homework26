package movies;

import java.util.*;

public class MovieIndex {
    private final Map<String, List<Movie>> byActor = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    private final Map<String, List<Movie>> byDirector = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    private final Map<Integer, List<Movie>> byYear = new HashMap<>();
    private final Map<String, List<Appearance>> appearancesByActor = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);
    private final Map<String, Set<String>> actorsWithRoles = new TreeMap<>(String.CASE_INSENSITIVE_ORDER);

    public MovieIndex(List<Movie> movies){
        for (Movie m : movies) {
            if (!m.getDirectorName().isEmpty()) {
                byDirector.computeIfAbsent(m.getDirectorName(), k -> new ArrayList<>()).add(m);
            }
            byYear.computeIfAbsent(m.getYear(), k -> new ArrayList<>()).add(m);

            for (Actor a : m.getCast()) {
                String name = a.getFullName();
                if (name.isEmpty()) {
                    continue;
                }
                byActor.computeIfAbsent(name, k -> new ArrayList<>()).add(m);
                appearancesByActor.computeIfAbsent(name, k -> new ArrayList<>()).add(new Appearance(m, a));
                actorsWithRoles.computeIfAbsent(name, k -> new TreeSet<>(String.CASE_INSENSITIVE_ORDER))
                        .add(a.getRole());
            }
        }
    }

    public List<Movie> moviesByActor(String name) {
        return List.copyOf(byActor.getOrDefault(name.trim(), List.of()));
    }

    public List<Movie> moviesByDirector(String name) {
        return List.copyOf(byDirector.getOrDefault(name.trim(), List.of()));
    }

    public List<Movie> moviesByYear(int year) {
        return List.copyOf(byYear.getOrDefault(year, List.of()));
    }

    public List<Appearance> appearancesOf(String actorName) {
        return List.copyOf(appearancesByActor.getOrDefault(actorName.trim(), List.of()));
    }

    public Map<String, Set<String>> allActorsWithRoles() {
        return Collections.unmodifiableMap(actorsWithRoles);
    }
}
