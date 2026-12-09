package solutions;

public class Book {

    private String title;
    private String author;
    private int pages;
    private boolean checkedOut;

    public static int totalBooksCreated = 0;

    public Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = (pages >= 1) ? pages : 1;
        this.checkedOut = false;
        totalBooksCreated++;
    }

    public String getTitle() {
        return title;
    }

    public String getAuthor() {
        return author;
    }

    public int getPages() {
        return pages;
    }

    public boolean isCheckedOut() {
        return checkedOut;
    }

    public boolean borrow() {
        if (!checkedOut) {
            checkedOut = true;
            return true;
        }
        return false;
    }

    public void returnBook() {
        checkedOut = false;
    }

    @Override
    public String toString() {
        return "\"" + title + "\" by " + author + " (" + pages + " pages)";
    }
}
