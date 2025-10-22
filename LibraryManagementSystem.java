import java.util.ArrayList;
import java.util.Scanner;

// Book class
class Book {
    int id;
    String name;
    String author;

    Book(int id, String name, String author) {
        this.id = id;
        this.name = name;
        this.author = author;
    }

    void displayBook() {
        System.out.println("ID: " + id + ", Name: " + name + ", Author: " + author);
    }
}

// Main Library Management class
public class LibraryManagementSystem {
    static ArrayList<Book> books = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n--- Library Management System ---");
            System.out.println("1. Add Book");
            System.out.println("2. Display All Books");
            System.out.println("3. Search Book by Name");
            System.out.println("4. Remove Book by ID");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    displayBooks();
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    removeBook();
                    break;
                case 5:
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    System.out.println("Invalid choice! Try again.");
            }
        } while (choice != 5);
    }

    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine(); // consume newline
        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();
        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        books.add(new Book(id, name, author));
        System.out.println("Book added successfully!");
    }

    static void displayBooks() {
        if (books.isEmpty()) {
            System.out.println("No books in the library.");
        } else {
            System.out.println("\nBooks in Library:");
            for (Book book : books) {
                book.displayBook();
            }
        }
    }

    static void searchBook() {
        System.out.print("Enter Book Name to Search: ");
        String searchName = sc.nextLine();
        boolean found = false;
        for (Book book : books) {
            if (book.name.equalsIgnoreCase(searchName)) {
                book.displayBook();
                found = true;
            }
        }
        if (!found) {
            System.out.println("Book not found!");
        }
    }

    static void removeBook() {
        System.out.print("Enter Book ID to Remove: ");
        int removeId = sc.nextInt();
        boolean removed = books.removeIf(book -> book.id == removeId);
        if (removed) {
            System.out.println("Book removed successfully!");
        } else {
            System.out.println("Book ID not found!");
        }
    }
}
