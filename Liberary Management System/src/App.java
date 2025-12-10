import java.sql.ResultSet;
import java.util.Scanner;

public class App {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        System.out.println("\nWelcome to the liberary.\n");

        while(true) {
            System.out.println("\n1. Add a new book");
            System.out.println("2. Register a new member.");
            System.out.println("3. Issue a book to a member.");
            System.out.println("4. Return a book.");
            System.out.println("5. View all books.");
            System.out.println("6. View all issued books.");
            System.out.println("7. View all available(unissued) books.");
            System.out.println("8. Exit\n");

            int choice = sc.nextInt();
            sc.nextLine();

            switch(choice) {
                case 1:
                    // add a book
                    System.out.print("\nEnter the title of the book: ");
                    String bookTitle = sc.nextLine();
                    System.out.print("Enter the name of author: ");
                    String bookAuthor = sc.nextLine();
                    Books newBook = new Books(bookTitle, bookAuthor, true);
                    LiberaryOps addBook = new LiberaryOps();
                    addBook.addBook(newBook);
                    System.out.println("\nBook added successfully.");
                    break;

                case 2:
                    // register member
                    System.out.print("\nEnter the name of the member: ");
                    String memName = sc.nextLine();
                    System.out.print("Enter contact number: ");
                    String memContact = sc.nextLine();
                    Members newMem = new Members(memName,  memContact);
                    LiberaryOps addMem = new LiberaryOps();
                    addMem.registerMember(newMem);
                    System.out.println("\nMember registered successfully.");
                    break;

                case 3:
                    // issue book
                    System.out.print("\nEnter the book ID: ");
                    int bookId = sc.nextInt();
                    sc.nextLine();
                    // If the book is not available.
                    LiberaryOps check = new LiberaryOps();
                    if(!check.isBookAvailable(bookId)) {
                        System.out.println("\nSorry, this book isn't available.");
                    }
                    // If the book is available.
                    else {
                        System.out.print("Enter the member ID: ");
                        int memId = sc.nextInt();
                        sc.nextLine();
                        check.issueBook(bookId, memId);
                        System.out.println("\nBook with book ID " + bookId + " is issued to member ID " + memId);                    }
                    break;

                case 4:
                    // return book
                    System.out.print("\nEnter the book ID: ");
                    int returnBookId  = sc.nextInt();
                    sc.nextLine();
                    LiberaryOps returnCheck = new LiberaryOps();
                    // If book ID is not there in issued books.
                    if(returnCheck.isBookAvailable(returnBookId)) {
                        System.out.println("\nThis book is already there in the liberary. So cannot be returned.");
                    }

                    // If book ID is there in issued books.
                    else {
                        System.out.print("Enter the member ID: ");
                        int memReturnId = sc.nextInt();
                        sc.nextLine();
                        // if Member ID does not match the member who has issued the book.
                        if(!returnCheck.isMemMatch(returnBookId, memReturnId)) {
                            System.out.println("\nMember ID did not match with the member who issued the book.");
                        }

                        // if member ID matches successfully.
                        else {
                            returnCheck.returnBook(returnBookId, memReturnId);
                            System.out.println("\nMember with member ID " + memReturnId + " had returned the book with book ID " + returnBookId);
                        }
                    }

                    break;

                case 5:
                    // all books
                    System.out.println("\nBelow is the list of all books.\n");
                    LiberaryOps allBooks = new LiberaryOps();
                    ResultSet allRs = allBooks.getAllBooks();
                    try {
                        while(allRs.next()) {
                            System.out.println("Book ID : " + allRs.getInt("id") +
                                               ", Title: " + allRs.getString("title") +
                                               ", Author: " + allRs.getString("author") +
                                               ", Available: " + allRs.getBoolean("isAvailable")
                                               );
                        }
                    }
                    catch(Exception e) {
                        e.printStackTrace();
                    }
                    break;

                case 6:
                    // issued books
                    System.out.println("\nBelow is the list of all issued books.\n");
                    LiberaryOps allIssuedBooks = new LiberaryOps();
                    ResultSet allIssRs = allIssuedBooks.getAllIssuedBooks();
                    try {
                        while(allIssRs.next()) {
                            System.out.println("Book ID : " + allIssRs.getInt("id") +
                                               ", Title: " + allIssRs.getString("title") +
                                               ", Author: " + allIssRs.getString("author") +
                                               ", Available: " + allIssRs.getBoolean("isAvailable")
                                               );
                        }
                    }
                    catch(Exception e) {
                        e.printStackTrace();
                    }
                    break;

                case 7:
                    // available books
                    System.out.println("\nBelow is the list of all unissued books.\n");
                    LiberaryOps allAvailBooks = new LiberaryOps();
                    ResultSet allAvailRs = allAvailBooks.getAllAvailableBooks();
                    try {
                        while(allAvailRs.next()) {
                            System.out.println("Book ID : " + allAvailRs.getInt("id") +
                                               ", Title: " + allAvailRs.getString("title") +
                                               ", Author: " + allAvailRs.getString("author") +
                                               ", Available: " + allAvailRs.getBoolean("isAvailable")
                                               );
                        }
                    }
                    catch(Exception e) {
                        e.printStackTrace();
                    }
                    break;

                case 8:
                    // exit
                    System.out.println("\nThanks for visiting our Liberary.");
                    sc.close();
                    System.exit(0);
                    break;
                default:
                    System.out.println("\n Please enter a valid choice.");
                    break;
            }
        }
    }
}
