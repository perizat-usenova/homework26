package movies;

public class Actor {
    private String fullName;
    private String role;

    public String getFullName() {
        return fullName == null ? "" : fullName.trim();
    }

    public String getRole() {
        return role == null ? "" : role.trim();
    }

    @Override
    public String toString() {
        return getFullName() + "( " + getRole() + ") ";
    }
}
