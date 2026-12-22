package az.iktex.library;

import java.util.Locale;
import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Library library = new Library();
        library.addItem(new Book("Clean Code", 1, "Robert Martin", 464));
        library.addItem(new Book("Effective Java", 2, "Joshua Bloch", 416));
        library.addItem(new Magazine("National Geographic", 3, 245));

        String command = "";
        while (!command.equals("EXIT")) {
            System.out.println("\nEnter command: ADD, SHOW, SEARCH, CHECKOUT, RETURN, EXIT");
            // Locale.ROOT olmasa, azərbaycanca kompüterdə "exit" sözü "EXİT" olur və switch onu tanımır
            command = scanner.nextLine().trim().toUpperCase(Locale.ROOT);

            switch (command) {
                case "ADD":
                    addItem(library);
                    break;
                case "SHOW":
                    library.showAllItems();
                    break;
                case "SEARCH":
                    library.searchByTitle(readText("Keyword: "));
                    break;
                case "CHECKOUT":
                    library.checkOutItem(readNumber("Id: "));
                    break;
                case "RETURN":
                    library.returnItem(readNumber("Id: "));
                    break;
                case "EXIT":
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid command, try again.");
            }
        }
    }

    private static void addItem(Library library) {
        String type = readText("Type (BOOK or MAGAZINE): ").toUpperCase(Locale.ROOT);
        switch (type) {
            case "BOOK":
                library.addItem(new Book(readText("Title: "), readNumber("Id: "),
                        readText("Author: "), readNumber("Pages: ")));
                break;
            case "MAGAZINE":
                library.addItem(new Magazine(readText("Title: "), readNumber("Id: "),
                        readNumber("Issue number: ")));
                break;
            default:
                System.out.println("Unknown type: " + type);
        }
    }

    private static String readText(String message) {
        System.out.print(message);
        return scanner.nextLine().trim();
    }

    // Rəqəm yazılmayanda parseInt xəta atardı, ona görə mətn əvvəlcə yoxlanılır (ən çox 9 rəqəm int-ə sığır)
    private static int readNumber(String message) {
        String text = readText(message);
        while (!text.matches("[0-9]{1,9}")) {
            System.out.println("Please enter a number.");
            text = readText(message);
        }
        return Integer.parseInt(text);
    }
}
