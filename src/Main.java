import model.Book;
import service.Library;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Library library = new Library();
        Scanner sc = new Scanner(System.in);

        // Pre-added books
        library.addBook(new Book(1, "Java Basics", "James Gosling"));
        library.addBook(new Book(2, "Python Guide", "Guido van Rossum"));
        library.addBook(new Book(3, "Data Structures", "Mark Allen"));

        while (true) {
            System.out.println("\n===== 📚 Library Management System =====");
            System.out.println("1️⃣ Add Book");
            System.out.println("2️⃣ Issue Book");
            System.out.println("3️⃣ Return Book");
            System.out.println("4️⃣ Search Book");
            System.out.println("5️⃣ Show All Books");
            System.out.println("6️⃣ Exit");
            System.out.print("👉 Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter Book ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();

                    System.out.print("Enter Book Title: ");
                    String title = sc.nextLine();

                    System.out.print("Enter Author Name: ");
                    String author = sc.nextLine();

                    library.addBook(new Book(id, title, author));
                    break;

                case 2:
                    System.out.print("Enter Book ID to issue: ");
                    library.issueBook(sc.nextInt());
                    break;

                case 3:
                    System.out.print("Enter Book ID to return: ");
                    library.returnBook(sc.nextInt());
                    break;

                case 4:
                    System.out.print("Enter Book Title to search: ");
                    String searchTitle = sc.nextLine();
                    library.searchBook(searchTitle);
                    break;

                case 5:
                    library.showAllBooks();
                    break;

                case 6:
                    System.out.println("👋 Thank you for using Library Management System!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}
