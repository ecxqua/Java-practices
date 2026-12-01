package ru.urfu.student.library.model;

public class Magazine extends LibraryItem {
    private int issueNumber;

    public Magazine(String title, int year, ItemStatus status, int issueNumber) {
        super(title, year, status);
        this.issueNumber = issueNumber;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public String getCategory() {
        return "Журнал";
    }

    @Override
    public String toString() {
        return super.toString() + ", выпуск №" + issueNumber;
    }
}
