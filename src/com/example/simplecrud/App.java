package com.example.simplecrud;

import java.util.List;
import java.util.Optional;
import java.util.Scanner;

public class App {
    private final Scanner scanner = new Scanner(System.in);
    private final BookRepository repository = new BookRepository();

    public static void main(String[] args) {
        new App().run();
    }

    private void run() {
        while (true) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> listBooks();
                case "2" -> addBook();
                case "3" -> editBook();
                case "4" -> deleteBook();
                case "5" -> {
                    System.out.println("Goodbye.");
                    return;
                }
                default -> System.out.println("Choose a valid option.");
            }

            System.out.println();
        }
    }

    private void printMenu() {
        System.out.println("=== Simple Java SQLite CRUD ===");
        System.out.println("1. List books");
        System.out.println("2. Add book");
        System.out.println("3. Edit book");
        System.out.println("4. Delete book");
        System.out.println("5. Exit");
        System.out.print("Select: ");
    }

    private void listBooks() {
        List<Book> books = repository.findAll();

        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }

        for (Book book : books) {
            System.out.printf("%d | %s | %s | %d%n", book.getId(), book.getTitle(), book.getAuthor(), book.getYear());
        }
    }

    private void addBook() {
        String title = askRequired("Title: ");
        String author = askRequired("Author: ");
        int year = askYear("Year: ");

        Book book = repository.create(title, author, year);
        System.out.println("Added book with id " + book.getId());
    }

    private void editBook() {
        int id = askYear("Book id: ");
        Optional<Book> existing = repository.findById(id);

        if (existing.isEmpty()) {
            System.out.println("Book not found.");
            return;
        }

        String title = askOptional("Title [" + existing.get().getTitle() + "]: ", existing.get().getTitle());
        String author = askOptional("Author [" + existing.get().getAuthor() + "]: ", existing.get().getAuthor());
        int year = askOptionalYear("Year [" + existing.get().getYear() + "]: ", existing.get().getYear());

        boolean updated = repository.update(id, title, author, year);
        System.out.println(updated ? "Book updated." : "Book not updated.");
    }

    private void deleteBook() {
        int id = askYear("Book id: ");
        boolean deleted = repository.delete(id);
        System.out.println(deleted ? "Book deleted." : "Book not found.");
    }

    private String askRequired(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            if (!value.isEmpty()) {
                return value;
            }
            System.out.println("Value is required.");
        }
    }

    private String askOptional(String prompt, String currentValue) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        return value.isEmpty() ? currentValue : value;
    }

    private int askYear(String prompt) {
        while (true) {
            System.out.print(prompt);
            String value = scanner.nextLine().trim();
            try {
                return Integer.parseInt(value);
            } catch (NumberFormatException exception) {
                System.out.println("Enter a valid number.");
            }
        }
    }

    private int askOptionalYear(String prompt, int currentValue) {
        System.out.print(prompt);
        String value = scanner.nextLine().trim();
        if (value.isEmpty()) {
            return currentValue;
        }

        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException exception) {
            System.out.println("Invalid number. Keeping current value.");
            return currentValue;
        }
    }
}
