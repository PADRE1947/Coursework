import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Library {

    private List<Book> books = new ArrayList<>();
    private List<Member> members = new ArrayList<>();

    public void addBook(Book book) {
        books.add(book);
    }

    public void registerMember(Member member) {
        members.add(member);
    }

    public boolean lendBook(Book book, Member member) {

        if (!book.isAvailable()) {
            System.out.println("Book already on loan.");
            return false;
        }

        Loan loan = new Loan(
                member,
                book,
                LocalDate.now(),
                LocalDate.now().plusDays(14));

        member.addLoan(loan);
        book.setAvailable(false);

        return true;
    }

    public boolean returnBook(Book book, Member member) {

        for (Loan loan : member.getLoans()) {
            if (loan.getBook().equals(book)) {

                member.removeLoan(loan);
                book.setAvailable(true);

                return true;
            }
        }

        return false;
    }

    public Book searchBook(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                return b;
            }
        }
        return null;
    }

    @Override
    public String toString() {
        return "Books=" + books +
                "\nMembers=" + members;
    }
}
