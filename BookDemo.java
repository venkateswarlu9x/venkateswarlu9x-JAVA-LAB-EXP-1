public class BookDemo {

    public static void main(String[] args) {

        // Object using Default Constructor
        Book b1 = new Book();

        // Object using Parameterized Constructor
        Book b2 = new Book("Java Programming",
                           "James Gosling", 750.0);

        // Object using Overloaded Constructor (2 parameters)
        Book b3 = new Book("Python Basics",
                           "Guido van Rossum");

        // Object using Overloaded Constructor (different parameters)
        Book b4 = new Book("C Programming", 450.0);

        // Display all objects
        System.out.println("BOOK DETAILS");
        System.out.println("======================");

        b1.display();
        b2.display();
        b3.display();
        b4.display();
    }
}
