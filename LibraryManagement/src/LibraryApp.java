
import java.time.LocalDate;

public class LibraryApp {
    public static void main(String[] args) throws Exception {
        Catalog catalog = new Catalog();
        LibraryService library = new LibraryService(catalog);

        Rack r1 = new Rack(1);
        catalog.addRack(r1);

        Shelf s1 = new Shelf(1, "animal");
        Shelf s2 = new Shelf(2, "scinece");
        Shelf s3 = new Shelf(3, "history");

        catalog.addShelfToRack(1, s1);
        catalog.addShelfToRack(1, s2);
        catalog.addShelfToRack(1, s3);

        Book b1 = new Book("B1", "Dogs", "GoF");
        Book b2 = new Book("B2", "cosmos", "Joshua Bloch");
        Book b3 = new Book("B1", "human history", "GoF");

        catalog.addBookToShelf(1, b1);
        catalog.addBookToShelf(2, b2);
        catalog.addBookToShelf(3, b3);

        catalog.setStrategy(new TitleSearchStrrategy());
        Member student = new Student("a", "ali");

        boolean issued = library.issueBook("B2", student);
        System.out.println("issued: " + issued);
        Loan loan = library.getLoanById("B2");
        if(loan == null) System.err.println("Loan not found");
        loan.setEndDate(LocalDate.now().plusDays(15));
        double fine2 = library.returnBook("B2", new StudentFineStrategy());
        System.out.println("Fine after 15: " + fine2);
        double fine = library.returnBook("B2", new StudentFineStrategy());
        System.out.println("Fine: " + fine);

        

    }
}
