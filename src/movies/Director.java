package movies;

public class Director {
    private String fullName;

    public String getFullName() {
        return fullName == null ? "" : fullName.trim();
    }

    @Override
    public String toString() {
        return getFullName();
    }
}
