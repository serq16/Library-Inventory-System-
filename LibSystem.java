 import java.util.Scanner;

public class LibSystem {
    static Scanner sc = new Scanner(System.in);
    static final int MAX = 100;
    static Book[] books = new Book[MAX];
    static int count = 0;

    static void menu() {
        System.out.println("\n===== Library Inventory Menu =====");
        System.out.println("1. Add Book");
        System.out.println("2. Display All Books");
        System.out.println("3. Search Book by Title");
        System.out.println("4. Search Book by Author");
        System.out.println("5. Issue Book");
        System.out.println("6. Return Book");
        System.out.println("7. Remove Book");
        System.out.println("8. Sort by Price (Ascending)");
        System.out.println("9. Sort by Title (A–Z)");
        System.out.println("10. Show Issued Books");
        System.out.println("11. Show Available Books");
        System.out.println("12. Show Books by Price Range");
        System.out.println("13. Show Total Inventory Value");
        System.out.println("14. Show Most Expensive and Cheapest Book");
        System.out.println("15. Count of Books per Author");
        System.out.println("16. Exit");
        System.out.print("Enter choice: ");
    }

    // CORE FUNCTIONS

    static void addBooks() {
       System.out.print("How many books do you want to add? ");
        int n = sc.nextInt();
        sc.nextLine();

        for (int i = 0; i < n; i++) {
            if (count >= MAX) {
                System.out.println("Library is full!");
                return;
            }

            System.out.println("\nEnter details for book " + (i + 1));
            System.out.print("Title: ");
            String title = sc.nextLine();
            while (title.isEmpty()) {
           System.out.print("Title cannot be empty. Enter again: ");
                title = sc.nextLine();
            }

            System.out.print("Author: ");
            String author = sc.nextLine();
            while (author.isEmpty()) {
               System.out.print("Author cannot be empty. Enter again: ");
                author = sc.nextLine();
            }

            System.out.print("Price: ");
            double price = sc.nextDouble();
            sc.nextLine();
            while (price < 0) {
               System.out.print("Price cannot be negative. Enter again: ");
                price = sc.nextDouble();
                sc.nextLine();
            }

            books[count++] = new Book(title, author, price);
        }
    }

    static void displayAll() {
        if (count == 0) {
           System.out.println("No books in inventory.");
            return;
        }
        for (int i = 0; i < count; i++)
           System.out.println(books[i]);
    }

    static void searchByTitle() {
        System.out.print("Enter title to search: ");
        String key = sc.nextLine().toLowerCase();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (books[i].getTitle().toLowerCase().contains(key)) {
                System.out.println(books[i]);
                found = true;
            }
        }

        if (!found)System.out.println("No matching books found.");
    }

    static void searchByAuthor() {
        System.out.print("Enter author to search: ");
        String key = sc.nextLine().toLowerCase();
        boolean found = false;

        for (int i = 0; i < count; i++) {
            if (books[i].getAuthor().toLowerCase().contains(key)) {
                System.out.println(books[i]);
                found = true;
            }
        }

        if (!found) System.out.println("No matching books found.");
    }

    static void issueBook() {
        System.out.print("Enter book ID to issue: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                if (!books[i].isAvailable()) {
                  System.out.println("Book already issued!");
                } else {
                    books[i].issue();
                    System.out.println("Book issued successfully!");
                }
                return;
            }
        }
      System.out.println("Book not found.");
    }

    static void returnBook() {
        System.out.print("Enter book ID to return: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                if (books[i].isAvailable()) {
                    System.out.println("Book was not issued.");
                } else {
                    books[i].returnBook();
                    System.out.println("Book returned successfully!");
                }
                return;
            }
        }
        System.out.println("Book not found.");
    }

    static void removeBook() {
       System.out.print("Enter book ID to remove: ");
        int id = sc.nextInt();

        for (int i = 0; i < count; i++) {
            if (books[i].getId() == id) {
                System.out.println(books[i]);
                // shift remaining books
                for (int j = i; j < count - 1; j++) {
                    books[j] = books[j + 1];
                }
                count--;
             System.out.println("Book removed successfully!");
                return;
            }
        }
        System.out.println("Book not found.");
    }

    static void sortPriceAscending() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (books[j].getPrice() > books[j + 1].getPrice()) {
                    Book temp = books[j];
                    books[j] = books[j + 1];
                    books[j + 1] = temp;
                }
            }
        }
        System.out.println("Books sorted by price.");
        for (int i = 0; i < count; i++){
         System.out.println(books[i]);
    }
    }

    static void sortTitleAZ() {
        for (int i = 0; i < count - 1; i++) {
            for (int j = 0; j < count - i - 1; j++) {
                if (books[j].getTitle().compareToIgnoreCase(books[j + 1].getTitle()) > 0) {
                    Book temp = books[j];
                    books[j] = books[j + 1];
                    books[j + 1] = temp;
                }
            }
        }
        System.out.println("Books sorted by title.");
        for (int i = 0; i < count; i++){
            System.out.println(books[i]);
    }
    }

    static void showIssued() {
        boolean any = false;
        for (int i = 0; i < count; i++) {
            if (!books[i].isAvailable()) {
                System.out.println(books[i]);
                any = true;
            }
        }
        if (!any) System.out.println("No issued books.");
    }

    static void showAvailable() {
        boolean any = false;
        for (int i = 0; i < count; i++) {
            if (books[i].isAvailable()) {
                System.out.println(books[i]);
                any = true;
            }
        }
        if (!any) System.out.println("No available books.");
    }

    static void showByPriceRange() {
      System.out.print("Enter minimum price: ");
        double min = sc.nextDouble();
      System.out.print("Enter maximum price: ");
        double max = sc.nextDouble();

        boolean any = false;
        for (int i = 0; i < count; i++) {
            if (books[i].getPrice() >= min && books[i].getPrice() <= max) {
              System.out.println(books[i]);
                any = true;
            }
        }
        if (!any)System.out.println("No books found in this range.");
    }

    static void totalInventoryValue() {
        double sum = 0;
        for (int i = 0; i < count; i++)
            sum += books[i].getPrice();

        System.out.println("Total Inventory Value = " + sum);
    }

    static void showMostExpensiveAndCheapest() {
        if (count == 0) {
           System.out.println("No books in library.");
            return;
        }

        Book min = books[0];
        Book max = books[0];

        for (int i = 1; i < count; i++) {
            if (books[i].getPrice() < min.getPrice()) min = books[i];
            if (books[i].getPrice() > max.getPrice()) max = books[i];
        }

        System.out.println("Cheapest Book: " + min);
        System.out.println("Most Expensive Book: " + max);
    }

    static void countBooksPerAuthor() {
        if (count == 0) {
            System.out.println("No books to count.");
            return;
        }

        boolean[] visited = new boolean[count];

        for (int i = 0; i < count; i++) {
            if (!visited[i]) {
                int c = 1;
                visited[i] = true;
                for (int j = i + 1; j < count; j++) {
                    if (books[i].getAuthor().equalsIgnoreCase(books[j].getAuthor())) {
                        visited[j] = true;
                        c++;
                    }
                }
                System.out.println(books[i].getAuthor() + " -> " + c + " books");
            }
        }
    }
}


    