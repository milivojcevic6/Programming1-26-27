package tasks;

/*
 * Task 3: Book Class (Encapsulation + Static Counter)
 * Naloga 3: Razred Book
 *
 * Implement a Book class representing a library book:
 * - Private fields: title (String), author (String), pages (int), checkedOut (boolean)
 * - Public static field: totalBooksCreated (initialized to 0)
 * - Constructor:
 *     Book(String title, String author, int pages)
 *     Initializes title, author, pages (if pages < 1, set to 1), checkedOut = false,
 *     and increments totalBooksCreated.
 * - Getters: getTitle(), getAuthor(), getPages(), isCheckedOut()
 * - borrow(): if not checked out, sets checkedOut = true and returns true; otherwise returns false
 * - returnBook(): sets checkedOut = false
 * - toString(): returns "\"<title>\" by <author> (<pages> pages)"
 */
public class Book {

    private String title;
    private String author;
    private int pages;
    private boolean checkedOut;

    public static int totalBooksCreated = 0;

    public Book(String title, String author, int pages) {
        // TODO
    }

    public String getTitle() {
        // TODO
        return "";
    }

    public String getAuthor() {
        // TODO
        return "";
    }

    public int getPages() {
        // TODO
        return 0;
    }

    public boolean isCheckedOut() {
        // TODO
        return false;
    }

    public boolean borrow() {
        // TODO
        return false;
    }

    public void returnBook() {
        // TODO
    }

    @Override
    public String toString() {
        // TODO
        return "";
    }
}
