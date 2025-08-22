package library;

import java.util.ArrayList;
import java.util.List;

public class LegacyLibrary {
    private List<Book> library = new ArrayList<>();

    public void addBook(Book book) {
        library.add(book);
        logger("Book '%s' added successfully".formatted(book.name()));
    }

    public void printBooks() {
        logger("Books: " + library);
    }

    public void getBook(int id) {
        var found = library.stream().filter(book -> book.id() == id).findFirst();
        if (found.isPresent()) {
            logger("Book with id = %d: Name: %s, Description: %s".formatted(id, found.get().name(), found.get().description()));
        } else {
            logger("Book with id = %d doesn't exist".formatted(id));
        }
    }

    public void removeBook(int id) {
        var found = library.stream().filter(book -> book.id() == id).findFirst();
        if (found.isPresent()) {
            library.remove(found.get());
            logger("Book with id = %d was removed".formatted(id));
        } else {
            logger("Book with id = %d doesn't exist".formatted(id));
        }
    }

    private void logger(String message) {
        System.out.println("[LIBRARY]: " + message);
    }
}
