package practice5;

public class Magazine extends LibraryItem {
    private int issue;

    public Magazine(String title, int year, int issue) {
        super(title, year);
        this.issue = issue;
    }

    @Override
    public String getCategory() {
        return "Журнал";
    }

    @Override
    public String toString() {
        return super.toString() + ", выпуск №" + issue;
    }
}
