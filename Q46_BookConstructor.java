class Book {
    String title;
    String author;
    int pages;

    Book(String title, String author, int pages) {
        this.title = title;
        this.author = author;
        this.pages = pages;
    }

    void displayBook() {
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Pages: " + pages);
        System.out.println();
    }
}

public class Q46_BookConstructor {
    public static void main(String[] args) {
        Book book1 = new Book("Java Basics", "John Smith", 150);
        Book book2 = new Book("Learning Programming", "Mary Jones", 220);

        book1.displayBook();
        book2.displayBook();
    }
}
