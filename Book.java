class Book {

    // Data members
    String title;
    String author;
    double price;

    // 1. Default Constructor
    Book() {
        title = "Unknown";
        author = "Unknown";
        price = 0.0;
    }

    // 2. Parameterized Constructor
    Book(String t, String a, double p) {
        title = t;
        author = a;
        price = p;
    }

    // 3. Overloaded Constructor (Two Parameters)
    Book(String t, String a) {
        title = t;
        author = a;
        price = 500.0;
    }

    // 4. Another Overloaded Constructor
    Book(String t, double p) {
        title = t;
        author = "Not Specified";
        price = p;
    }

    // Display method
    void display() {
        System.out.println("Book Title: " + title);
        System.out.println("Author: " + author);
        System.out.println("Price: Rs. " + price);
        System.out.println("----------------------");
    }
}
