class Book {

    String title;
    String author;
    int year;

    Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Title: " + title + ", Author: " + author + ", Year: " + year;
    }
}

public class q11 {
    public static void main(String[] args) {

        Book b1 = new Book("It Ends With US", "UJJWAL SINGH", 2005);

        System.out.println(b1);
    }
}