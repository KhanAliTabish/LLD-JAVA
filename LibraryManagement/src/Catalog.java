import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;

public class Catalog {
    private final Map<String, Book> books = new HashMap<>();
    private final Map<Integer,Shelf > shelves = new HashMap<>();
    private final Map<Integer, Rack> racks = new HashMap<>();
    private ISearchStrategy strategy;

    public Collection<Rack> getRacks(){
        return this.racks.values();
    }

    public void addRack(Rack rack){
        racks.put(rack.getId(), rack);
    }

    public Collection<Shelf> getShelves(){
        return this.shelves.values();
    }

    public void addShelf(Shelf shelf){
        shelves.put(shelf.getId(), shelf);
    }

    public void addShelfToRack(int rackId,Shelf shelf){
        Rack rack = racks.get(rackId);
        if (rack == null) throw new IllegalArgumentException("Shelf not found");
        rack.addShelf(shelf);
        shelf.setRack(rack);
        addShelf(shelf);
    }

    public Collection<Book> getBooks(){
        return this.books.values();
    }

    public Book getBookById(String id){
        return books.get(id);
    }

    public void addBook(Book book){
        books.put(book.getId(), book);
    }

    public void addBookToShelf(int id, Book book){
        Shelf shelf = shelves.get(id);
        if (shelf == null) throw new IllegalArgumentException("Shelf not found");
        shelf.addBook(book);
        book.setShelf(shelf);
        addBook(book);
    }

    public ISearchStrategy getStrategy() {
      return this.strategy;
    }

    public void setStrategy(ISearchStrategy value) {
      this.strategy = value;
    }

    public List<Book> search(String query){
        return strategy.search(new ArrayList<>(books.values()), query);
    }


}
