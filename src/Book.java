public class Book {

    private String title;
    private Author author;
    private int publicationYear;

    public Book(String title, Author author, int year) {

        this.title = title;
        this.author = author;
        this.publicationYear = year;
    }

    public String getTitle() {
        return this.title;
    }

    public Author getAuthor() {
        return this.author;
    }

    public int getYear() {
        return this.publicationYear;
    }

    public void setYear(int year) {
        this.publicationYear = year;
    }

}
