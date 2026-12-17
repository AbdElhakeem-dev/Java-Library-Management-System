
import java.time.LocalDate;

public class Magazine extends LibraryItem {

    private String publisher;
    private int issueNumber;
    private LocalDate publicationDate;

    public Magazine(String title, String publisher,
                    int issueNumber, LocalDate publicationDate) {

        super(title);

        this.publisher = publisher;
        this.issueNumber = issueNumber;
        this.publicationDate = publicationDate;
    }

    public String getPublisher() {
        return publisher;
    }

    public void setPublisher(String publisher) {
        this.publisher = publisher;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    public void setIssueNumber(int issueNumber) {
        this.issueNumber = issueNumber;
    }

    public LocalDate getPublicationDate() {
        return publicationDate;
    }

    public void setPublicationDate(LocalDate publicationDate) {
        this.publicationDate = publicationDate;
    }

    @Override
    public String getDetails() {

        return "Magazine #" + getId()
                + " - " + getTitle()
                + " | Publisher: " + publisher
                + " | Issue: " + issueNumber
                + " | Published: " + publicationDate;
    }

    @Override
    public double calculateLateFee(int daysLate) {

        return Math.max(0, daysLate);


    }
}
