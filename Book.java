class Book {
    int isbn;
    String title;
    String author;

    static int totalBooks = 0;

    // Static block
    static {
        System.out.println("Library Book Management System Ready!");
    }

    // Constructor
    Book(int i, String t, String a) {
        isbn = i;
        title = t;
        author = a;
        totalBooks++;
    }

    // Display book details
    void display() {
        System.out.println("ISBN: " + isbn);
        System.out.println("Title: " + title);
        System.out.println("Author: " + author);
        System.out.println();
    }

    // Static method
    static void displayCount() {
        System.out.println("Total Books: " + totalBooks);
    }

    public static void main(String[] args) {

        Book b1 = new Book(101, "Java", "James");
        Book b2 = new Book(102, "Python", "Guido");
        Book b3 = new Book(103, "C Programming", "Dennis");
        Book b4 = new Book(104, "C++", "Bjarne");

        System.out.println("\nBook Details:");

        b1.display();
        b2.display();
        b3.display();
        b4.display();

        displayCount();
    }
}
