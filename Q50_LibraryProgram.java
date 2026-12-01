class Book50 {
    private String title;
    private boolean available;

    Book50(String title) {
        this.title = title;
        this.available = true;
    }

    public String getTitle() {
        return title;
    }

    public boolean isAvailable() {
        return available;
    }

    public void borrowBook() {
        if (available) {
            available = false;
            System.out.println(title + " has been borrowed.");
        } else {
            System.out.println(title + " is not available.");
        }
    }

    public void returnBook() {
        available = true;
    }
}

public class Q50_LibraryProgram {
    public static void main(String[] args) {
        Book50[] books = {
            new Book50("Java Basics"),
            new Book50("OOP for Beginners"),
            new Book50("Learning Programming")
        };

        System.out.println("Availability before borrowing:");
        for (Book50 book : books) {
            System.out.println(book.getTitle() + ": " +
                    (book.isAvailable() ? "Available" : "Not available"));
        }

        books[0].borrowBook();

        System.out.println("\nAvailability after borrowing:");
        for (Book50 book : books) {
            System.out.println(book.getTitle() + ": " +
                    (book.isAvailable() ? "Available" : "Not available"));
        }
    }
}
