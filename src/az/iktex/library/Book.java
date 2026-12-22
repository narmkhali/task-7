package az.iktex.library;

public class Book extends Item {

    private final String author;
    private final int pages;

    public Book(String title, int id, String author, int pages) {
        super(title, id);
        this.author = author;
        this.pages = pages;
    }

    @Override
    public void displayInfo() {
        System.out.println("[Book] #" + getId() + " " + getTitle() + ", author: " + author
                + ", pages: " + pages + " (" + getStatus() + ")");
    }
}
