public class Book {
    String title;
    String author;

    public Book(String title, String author) {
        this.title = title;
        this.author = author;
    }

    public static void main(String[] args) {
        Book[] books = new Book[3];

        books[0] = new Book("The Great Gatsby", "F. Scott Fitzgerald");
        books[1] = new Book("1984", "George Orwell");
        books[2] = new Book("1984", "George Orwell");

        for (int i = 0; i < books.length; i++) {
            System.out.println("Title: " + books[i].title + ", Author: " + books[i].author);
        }
    }
}
