package library;

public interface Library {
    void addBook(Book book);
    void getAllBooks();
    void getBookById(int id);
    void removeBook(int id);
}
