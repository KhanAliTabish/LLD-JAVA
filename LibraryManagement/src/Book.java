public class Book {
    private String id; //isbn
    private String title;
    private String author;
    private Shelf shelf;
    private BookStatus status;

    public Book(String id, String title,String author){
        this.id = id;
        this.author = author;
        this.title = title;
        this.status = BookStatus.AVAILABLE;
    }

    public String getId() {
      return this.id;
    }
    public void setId(String value) {
      this.id = value;
    }

    public String getTitle() {
      return this.title;
    }
    public void setTitle(String value) {
      this.title = value;
    }

    public String getAuthor() {
      return this.author;
    }
    public void setAuthor(String value) {
      this.author = value;
    }

    public Shelf getShelf() {
      return this.shelf;
    }
    public void setShelf(Shelf value) {
      this.shelf = value;
    }

    public BookStatus getStatus() {
      return this.status;
    }
    public void setStatus(BookStatus value) {
      this.status = value;
    }
}
