package practice5;

public abstract class LibraryItem implements Comparable<LibraryItem> {
    private String title;
    private int year;

    public LibraryItem(String title, int year) {
        this.title = title;
        this.year = year;
    }

    public String getTitle() {
        return title;
    }

    public int getYear() {
        return year;
    }

    public abstract String getCategory();

    @Override
    public int compareTo(LibraryItem other) {
        return Integer.compare(this.year, other.year);
    }

    @Override
    public String toString() {
        return "[" + getCategory() + "] " + title + " (" + year + ")";
    }
}
