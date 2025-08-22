import library.Book;
import library.Library;
import library.LibraryAdapter;

import java.util.Scanner;

public class UzumMain {
    private static Integer id = 1;

    public static void main(String[] args) {
        logger("""
                Welcome to Library! Please be silence\s
                Enter 0 to exit\s
                 \
                Enter 1 to add book\s
                 \
                Enter 2 to see books\s
                 \
                Enter 3 to get book\s
                 \
                Enter 4 to remove book
                """);

        LibraryAdapter adapter = new LibraryAdapter();
        Scanner scanner = new Scanner(System.in);

        while (scanner.hasNext()) {
            int action = scanner.nextInt();
            clientCode(adapter, scanner, action);
        }
    }

    private static void clientCode(Library library, Scanner scanner, int action) {
        switch (action) {
            case 0 -> System.exit(0);
            case 1 -> {
                logger("Enter book name: ");
                String name = scanner.next();
                scanner.nextLine();
                logger("Enter book description: ");
                String description = scanner.next();
                scanner.nextLine();
                library.addBook(new Book(id++, name, description));
            }
            case 2 -> library.getAllBooks();
            case 3 -> {
                logger("Enter book id: ");
                int bookId = scanner.nextInt();
                library.getBookById(bookId);
            }
            case 4 -> {
                logger("Enter book id: ");
                int bookId = scanner.nextInt();
                library.removeBook(bookId);
            }
        }
    }

    private static void logger(String message) {
        System.out.print("[LIBRARY]: " + message);
    }
}