import java.util.List;

public class TitleSearchStrrategy implements ISearchStrategy {

    @Override
    public List<Book> search(List<Book> books, String query) {
        return books.stream().filter(book -> book.getTitle().toLowerCase().contains(query.toLowerCase())).toList();
    }
    
}
