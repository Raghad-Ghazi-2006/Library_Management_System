package DataStructerProject;

public class Main {

    public static void main(String[] args) {
        LibraryLinkedList library = new LibraryLinkedList();

        library.addSection("Science");
        library.addSection("Engineering");
        library.addSection("Literature");
        library.addSection("History");

        // Add Books to the first section
        library.add(0, new BookNode("Physics", "100", "Ali", 5, 0));
        library.add(0, new BookNode("Biology", "101", "Ahmad", 3, 0));
        library.add(0, new BookNode("Chemistry", "102", "Omar", 4, 0));
        // Add Books to the second section
        library.add(1, new BookNode("Java", "200", "Sara", 6, 1));
        library.add(1, new BookNode("C++", "201", "Lina", 2, 1));

        // Test Search
        System.out.println("Search Test:");
        library.searchBook("Physics", "100");
        // Test Add To Cart
        System.out.println("Adding To Cart:");
        System.out.println(library.addToCart("100"));
        System.out.println(library.addToCart("200"));
        System.out.println(library.addToCart("7777"));
        // Test Return From Cart
        System.out.println("Return From Cart:");
        System.out.println(library.returnFromCart("100"));
        System.out.println(library.returnFromCart("9999"));
        // Adding already existed book in the cart to the cart
        System.out.println("Add Again:");
        System.out.println(library.addToCart("100"));
        System.out.println(library.addToCart("100"));
        // Confirm Borrowing
        System.out.println("Confirm Borrowing:");
        library.confirmBorrowing();
        // Test Empty Cart
        System.out.println("\nConfirm Empty Cart:");
        System.out.println(library.confirmBorrowing());
        //Test 4 book cart
        System.out.println(library.addToCart("100"));
        System.out.println(library.addToCart("101"));
        System.out.println(library.addToCart("102"));
        System.out.println(library.addToCart("200"));
        library.confirmBorrowing();
        //Add book with 0 copies
        System.out.println("Add book with 0 copies");
        library.add(0, new BookNode("Math", "300", "Khaled", 0, 0));
        System.out.println(library.addToCart("300"));
        //Delete a book that exist in the cart
        System.out.println("Delete a book that exist in the cart");
        library.addToCart("100");
        System.out.println(library.deleteBook(0, "100"));
        //Edite a book that exist in the cart
        System.out.println("Edite a book that exist in the cart");
        System.out.println(library.editBook(0, "100", "New Physics", "Ahmad", 10));
        //Add duplicated ISBN to the library
        System.out.println(library.add(1, new BookNode("New Book", "100", "Khaled", 5, 1)));
        // Test editing a book's title and maintaining the correct order.
        System.out.println(library.editBook(0, "101", "Zoology", "Ahmad", 3));
        library.confirmBorrowing();
        //testing the order of book linkedlist
        System.out.println("----------------------------------------------------------------------------------");
        BookNode cur = library.head.books.head;
        while (cur != null) {
            System.out.println(cur);
            cur = cur.next;
        }
        //testing the order of book linkedlist after editting a book
        System.out.println("----------------------------------------------------------------------------------");
        System.out.println(library.deleteBook(0, "300"));
        cur = library.head.books.head;
        while (cur != null) {
            System.out.println(cur);
            cur = cur.next;
        }
        // Test deleting a book that does not exist
        System.out.println("----------------------------------------------------------------------------------");
        System.out.println(library.deleteBook(0, "999"));
        // Test deleting a book from a non-existing section
        System.out.println(library.deleteBook(5, "300"));
        // Test deleting a book with a non-existing ISBN
        System.out.println(library.deleteBook(0, "999"));
        // Test editing a book that does not exist
        System.out.println(library.editBook(0, "999", "New Book", "Ali", 5));
        // Test editing a book in a non-existing section
        System.out.println(library.editBook(5, "100", "New Physics", "Ahmad", 10));
        // Test editing a book with negative copies
        System.out.println(library.editBook(0, "100", "New Physics", "Ahmad", -5));
        // Test editing a book with a null ISBN
        System.out.println(library.editBook(0, null, "New Physics", "Ahmad", 5));
        // Test editing a book with a null title
        System.out.println(library.editBook(0, "100", null, "Ahmad", 5));
        // Test editing a book with a null author
        System.out.println(library.editBook(0, "100", "New Physics", null, 5));
        System.out.println("----------------------------------------------------------------------------------");
        // Test searching for an existing book
        System.out.println(library.searchBook("Physics", "100"));
        // Test searching for a non-existing book
        library.searchBook("Unknown", "999");
        // Test searching with an incorrect title
        library.searchBook("Wrong Title", "100");
        System.out.println("----------------------------------------------------------------------------------");
        // Test updating book copies after confirming borrowing
        System.out.println(library.addToCart("100"));
        library.confirmBorrowing();
        library.searchBook("Physics", "100");
        // Test confirming borrowing after the cart has been emptied
        System.out.println(library.confirmBorrowing());
    }
}
