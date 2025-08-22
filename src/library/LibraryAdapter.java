package library;

public class LibraryAdapter implements Library{

    private LegacyLibrary legacyLibrary;

    public LibraryAdapter() {
        this.legacyLibrary = new LegacyLibrary();
    }

    @Override
    public void addBook(Book book) {
        legacyLibrary.addBook(book);
    }

    @Override
    public void getAllBooks() {
        legacyLibrary.printBooks();
    }

    @Override
    public void getBookById(int id) {
        legacyLibrary.getBook(id);
    }

    @Override
    public void removeBook(int id) {
        legacyLibrary.removeBook(id);
    }
}
