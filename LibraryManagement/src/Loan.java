
import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class Loan {
    private final Book book;
    private final Member member;
    private final LocalDate startDate;
    private LocalDate endDate;

    public Loan(Book book, Member member) {
        this.book = book;
        this.member = member;
        this.startDate = LocalDate.now();
    }


    public LocalDate getEndDate() {
      return this.endDate;
    }
    public void setEndDate(LocalDate value) {
      this.endDate = value;
    }

    public Book getBook() {
      return this.book;
    }

  
    public Member getMember() {
      return this.member;
    }
    

    public LocalDate getStartDate() {
      return this.startDate;
    }

    public long getDaysLoaned() {
        return ChronoUnit.DAYS.between(startDate, endDate != null ? endDate : LocalDate.now());
    }

    public void returnBook(Book book){
        book.setStatus(BookStatus.AVAILABLE);
        setEndDate(LocalDate.now());
    }
   
}
