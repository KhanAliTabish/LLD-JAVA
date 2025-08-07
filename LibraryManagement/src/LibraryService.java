import java.util.HashMap;
import java.util.Map;

public class LibraryService {
    private final Catalog catalog;
    private final Map<String, Loan> activeLoans = new HashMap<>();

    public LibraryService(Catalog catalog){
        this.catalog = catalog;
    }

    public boolean issueBook(String bookId, Member member){
        Book book = catalog.getBookById(bookId);
        if(book == null || book.getStatus() != BookStatus.AVAILABLE){
            return false;
        }
        book.setStatus(BookStatus.BORROWED);
        Loan loan = new Loan(book, member);
        activeLoans.put(bookId, loan);
        return true;
    }

    public double returnBook(String bookId, IFineStrategy fineStrategy){
        Loan loan = activeLoans.get(bookId);
        if(loan == null) return 0;
        loan.returnBook(loan.getBook());
        return fineStrategy.calculateFine(loan.getDaysLoaned());
    }

    public Loan getLoanById(String bookId){
        return activeLoans.get(bookId);
    }
}
