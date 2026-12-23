public class Main {
    static Scanner sc = new Scanner(System.in);
    public static void main(String[] args) {
        LibSystem libSystem=new LibSystem();
        int choice;

        do {
            libSystem.menu();
            choice = sc.nextInt();
            sc.nextLine(); // clear newline

            switch (choice) {
                case 1: libSystem.addBooks(); break;
                case 2: libSystem.displayAll(); break;
                case 3: libSystem.searchByTitle(); break;
                case 4: libSystem.searchByAuthor(); break;
                case 5: libSystem.issueBook(); break;
                case 6: libSystem.returnBook(); break;
                case 7: libSystem.removeBook(); break;
                case 8: libSystem.sortPriceAscending(); break;
                case 9: libSystem.sortTitleAZ(); break;
                case 10:libSystem.showIssued(); break;
                case 11:libSystem.showAvailable(); break;
                case 12:libSystem.showByPriceRange(); break;
                case 13:libSystem.totalInventoryValue(); break;
                case 14:libSystem.showMostExpensiveAndCheapest(); break;
                case 15:libSystem.countBooksPerAuthor(); break;
                case 16: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid choice.");
            }

        } while (choice != 16);
    }

}