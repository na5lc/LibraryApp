public class Book extends Item {
    private String author;

    public Book(String id, String title, String author) {
        super(id, title);
        this.author = author;
    }

    public String getAuthor() {
        return author;
    }

    public int getLoanDays() {
        return 14;
    }

    public String getDetails() {
        return "Book: " + getTitle() + " by " + author;
    }

    public String toFileLine() {
        return "Book," + getId() + "," + getTitle() + "," + author + "," + isBorrowed();
    }
}
