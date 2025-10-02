import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice = 0;
        System.out.println("Welcome to Book Portal !!!");
        do {
            System.out.println("1. Add new Book");
            System.out.println("2. List all Books");
            System.out.println("3. Update Book Availability");
            System.out.println("4. Delete a Book");
            System.out.println("5. Find a Book");
            System.out.println("6. Available Books");
            System.out.println("7. Sort Books");
            System.out.println("8. Exit");

            System.out.println();
            System.out.print("Enter the choice : ");
            choice = sc.nextInt();
            System.out.println();

            switch (choice){
                case 1 -> AddBook.addBook();
                case 2 -> ListBooks.listBooks();
                case 3 -> UpdateBookAvailability.updateAvailability();
                case 4 -> DeleteBook.deleteBook();
                case 5 -> FindBook.findBook();
                case 6 -> AvailableBooks.availableBooks();
                case 7 -> SortBooks.sortBooks();
                case 8 -> System.out.println("Thank you for using!");
            }
        } while(choice != 8);
    }
}
