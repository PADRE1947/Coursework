public class LibraryDemo {

    public static void main(String[] args) {

        Library library = new Library();

        Book b1 = new Book("001", "Java Basics", "John");
        Book b2 = new Book("002", "OOP Concepts", "David");
        Book b3 = new Book("003", "Database Systems", "Mark");

        Member m1 = new Member("M01", "Alice");
        Member m2 = new Member("M02", "Bob");

        library.addBook(b1);
        library.addBook(b2);
        library.addBook(b3);

        library.registerMember(m1);
        library.registerMember(m2);

        System.out.println("Before Lending");
        System.out.println(library);

        library.lendBook(b1, m1);
        library.lendBook(b2, m2);

        // Rejected operation
        library.lendBook(b1, m2);

        library.returnBook(b1, m1);

        System.out.println("\nAfter Operations");
        System.out.println(library);
    }
}
