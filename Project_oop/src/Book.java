import java.time.LocalDate;

public class Book extends LibraryItem {

    private String author;
    private LocalDate publicationDate;

    public Book(String title, String author, LocalDate publicationDate) {
        super(title);
        this.author = author;
        this.publicationDate = publicationDate;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    @Override
    public String getDetails() {
        return "Book #" + getId()
                + " - " + getTitle()
                + " | Author: " + author
                + " | Published: " + publicationDate;
    }

    @Override
    public double calculateLateFee(int daysLate) {
        return Math.max(0, daysLate) * 2;
    }
}