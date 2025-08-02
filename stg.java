import java.io.*;
import java.time.LocalDateTime;
import java.util.*;
import java.util.concurrent.AtomicInteger;

public class stg {
    public static void main(String[] args){
        Library library = Library.loadFromFile("library.dat").orElseGet("Library : : new");
        library.seedSampleDataIfEmpty();
        Scanner sc = new Scanner(System.in);
        boolean running = true;

        while(running){
            printMenu();
            System.out.println("Choose an option: ");
            String choice = sc.nextLine().trim();

            try{
                switch(choice){
                    case "1" -> library.listBooks();
                    case "2" -> library.listUsers();
                    case "3" -> borrowBookFlow(library, sc);
                    case "4" -> returnBookFlow(library, sc);
                    case "5" -> addBookFlow(library, sc);
                    case "6" -> addUserFlow(library, sc);
                    case "7" -> {
                        library.saveToFile("library.dat");
                        System.out.println("Saved. Exiting.");
                        running = false;
                    }
                    case "8" -> {
                        System.out.println("Existing without saving.");
                        running = false;
                    }
                    default -> System.out.println("Invalid option. Try again");
                }
            } catch(Exception e){
                System.out.println("Error: "+ e.getMessage());
            }

            System.out.println();
        }
        sc.close();
   }
}
