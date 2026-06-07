package internship_Kodbud;

import java.util.ArrayList;
import java.util.Scanner;

    class Book {

        int bookId;
        String title;
        String author;

        public Book(int bookId, String title, String author) {
            this.bookId = bookId;
            this.title = title;
            this.author = author;
        }

        public void displayBookDetails() {
            System.out.println("Book ID : " + bookId);
            System.out.println("Title   : " + title);
            System.out.println("Author  : " + author);
            System.out.println("---------------------------");
        }
    }

    public class library_management_system {

        static ArrayList<Book> books = new ArrayList<>();

        // Add Book
        public static void addBook(Scanner scanner) {

            System.out.print("Enter Book ID: ");
            int id = scanner.nextInt();
            scanner.nextLine();

            System.out.print("Enter Book Title: ");
            String title = scanner.nextLine();

            System.out.print("Enter Author Name: ");
            String author = scanner.nextLine();

            books.add(new Book(id, title, author));

            System.out.println("Book Added Successfully.");
        }

        // Display Books
        public static void displayBooks() {

            if (books.isEmpty()) {
                System.out.println("No Books Available.");
                return;
            }

            System.out.println("\n===== LIBRARY BOOK LIST =====");

            for (Book book : books) {
                book.displayBookDetails();
            }
        }

        // Search Book
        public static void searchBook(Scanner scanner) {

            scanner.nextLine();

            System.out.print("Enter Book Title to Search: ");
            String searchTitle = scanner.nextLine();

            boolean found = false;

            for (Book book : books) {

                if (book.title.equalsIgnoreCase(searchTitle)) {
                    System.out.println("\nBook Found:");
                    book.displayBookDetails();
                    found = true;
                }
            }

            if (!found) {
                System.out.println("Book Not Found.");
            }
        }

        // Remove Book
        public static void removeBook(Scanner scanner) {

            System.out.print("Enter Book ID to Remove: ");
            int removeId = scanner.nextInt();

            boolean removed = false;

            for (Book book : books) {

                if (book.bookId == removeId) {
                    books.remove(book);
                    System.out.println("Book Removed Successfully.");
                    removed = true;
                    break;
                }
            }

            if (!removed) {
                System.out.println("Book Not Found.");
            }
        }

        public static void main(String[] args) {

            Scanner scanner = new Scanner(System.in);
            int choice;

            do {

                System.out.println("\n===== LIBRARY MANAGEMENT SYSTEM =====");
                System.out.println("1. Add Book");
                System.out.println("2. Display All Books");
                System.out.println("3. Search Book by Title");
                System.out.println("4. Remove Book");
                System.out.println("5. Exit");

                System.out.print("Enter Your Choice: ");
                choice = scanner.nextInt();

                switch (choice) {

                    case 1:
                        addBook(scanner);
                        break;

                    case 2:
                        displayBooks();
                        break;

                    case 3:
                        searchBook(scanner);
                        break;

                    case 4:
                        removeBook(scanner);
                        break;

                    case 5:
                        System.out.println("Exiting Library Management System.");
                        break;

                    default:
                        System.out.println("Invalid Choice. Please Try Again.");
                }

            } while (choice != 5);

            scanner.close();
        }
    }