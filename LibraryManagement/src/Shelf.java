
import java.util.*;

public class Shelf {
    private int id;
    private final String category;
    private Rack rack;
    private Map<String, Book> books = new HashMap<>();

    public Shelf(int id, String category){
        this.id = id;
        this.category = category;
    }
    
    public Shelf(int id, String category,Rack rack){
        this.id = id;
        this.rack = rack;
        this.category = category;
    }

    public int getId() {
      return this.id;
    }

    public void setId(int value) {
      this.id = value;
    }

    public Rack getRack() {
      return this.rack;
    }

    public void setRack(Rack value) {
      this.rack = value;
    }

    public Collection<Book> getBooks() {
      return this.books.values();
    }


    public void addBook(Book book){
        books.put(book.getId(),book);
    }

    public String getCategory() {
      return this.category;
    }
    
}
