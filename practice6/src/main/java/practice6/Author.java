package practice6;

public record Author(String name, int birthYear) implements Comparable<Author> {
    @Override
    public int compareTo(Author other) {
        return this.name.compareTo(other.name);
    }
}
