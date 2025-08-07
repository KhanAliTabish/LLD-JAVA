
import java.util.List;

public interface ISearchStrategy {
    List<Book> search(List<Book> books, String query);
}
