package ui;

import model.CrimeDatabase;
import model.CrimeRecord;
import persistence.JsonReader;
import persistence.JsonWriter;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
// Crime Records Management System
public class CrimeApp {
    private static final String JSON_STORE = "./data/crimeDatabase.json";
    private CrimeDatabase crimeDatabase;
    private Scanner input;
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    // EFFECTS: creates an instance of the CrimeApp console ui system
    public CrimeApp() throws FileNotFoundException {
        runCrime();
    }

    // MODIFIES: this
    // EFFECTS: initializes the system 
    public void init() {
        crimeDatabase = new CrimeDatabase();
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);
    }

    // MODIFIES: this
    // EFFECTS: processes the user input
    public void runCrime() {
        init();

        boolean keepRunning = true;
        String command = null;

        while (keepRunning) {
            displayMenu();
            command = input.next().toLowerCase();

            if (command.equals("q")) {
                keepRunning = false;
                quitApp();
            } else {
                processCommand(command);
            }
        }

        System.out.println("\nGoodbye");
    }

    // MODIFIES: this
    // EFFECTS: process the user command
    @SuppressWarnings("methodlength") 
    private void processCommand(String inputCommand) {
        switch (inputCommand) {
            case "a":
                addCrimeRecord();
                break;
            case "v":
                viewAllCrimes();
                break;
            case "d":
                viewCrimeDescription();
                break;
            case "f":
                searchCrimeByKeyword();
                break;
            case "m":
                markCrimeStatus();
                break;
            case "u":
                displayCrimesToSolve();
                break;
            case "s":
                saveCrimeDatabase();
                break;
            case "l":
                loadCrimeDatabase();
                break;
            default:
                System.out.println("Invalid input...");
        }
    }
    

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\nSelect from: ");
        System.out.println("\ta -> add a new crime");
        System.out.println("\tv -> view all crimes");
        System.out.println("\td -> view crime description");
        System.out.println("\tf -> search crime by keyword");
        System.out.println("\tm -> mark crime status as solved/unsolved");
        System.out.println("\tu -> display unsolved crimes to solve");
        System.out.println("\ts -> save crime database to file");
        System.out.println("\tl -> load crime database from file");
        System.out.println("\tq -> quit");
    }

    // MODIFIES: this
    // EFFECTS: prompt the user for crime details and adds
    //          a new crime to the database
    private void addCrimeRecord() {
        System.out.print("Enter the crime type: ");
        String type = input.next();

        System.out.print("Enter location of the crime: ");
        String location = input.next();

        System.out.print("Enter date of crime (yyyy-mm-dd): ");
        String dateInput = input.next();
        LocalDate date = LocalDate.parse(dateInput);

        System.out.print("Enter the details/description (press Enter if none): ");
        input.nextLine();
        String description = input.nextLine();

        CrimeRecord crimeRecord = new CrimeRecord(type, location, date);
        crimeRecord.setDescription(description);

        crimeDatabase.addCrimeRecord(crimeRecord);

        System.out.println("\nCrime record added successfully!!");
    }

    // EFFECTS: displays all crime records in the crime database
    private void viewAllCrimes() {
        List<CrimeRecord> crimes = crimeDatabase.getAllCrimes();

        if (crimes.isEmpty()) {
            System.out.println("No crimes recorded yet");
        } else {
            System.out.println("\nAll Recorded Crimes: ");
            for (CrimeRecord c : crimes) {
                System.out.println(c);
            }
        }
    }

    // EFFECTS: display the description or details along with the crime record
    private void viewCrimeDescription() {
        System.out.print("Enter the Crime ID to view description: ");
        int id = input.nextInt();
        CrimeRecord record = crimeDatabase.findById(id);

        if (record != null) {
            System.out.println(record.getFullDetails());
        } else {
            System.out.println("No crime found with that ID");
        }
    }

    // EFFECTS: prompts the user for a type or location keyword
    // and displays all matching crime records
    private void searchCrimeByKeyword() {
        System.out.print("Enter a keyword to search crimes: ");
        String keyword = input.next();

        List<CrimeRecord> crimesByKeyword = crimeDatabase.searchByKeyword(keyword);

        if (crimesByKeyword.isEmpty()) {
            System.out.println("No crimes matched your search.");
        } else {
            System.out.println("\nSearch Results: ");
            for (CrimeRecord c : crimesByKeyword) {
                System.out.println(c);
            }
        }
    }

    // MODIFIES: CrimeRecord
    // EFFECTS: prompts the user to update the crime status
    private void markCrimeStatus() {
        System.out.print("Enter crime ID to update: ");
        int id = input.nextInt();
        CrimeRecord record = crimeDatabase.findById(id);

        if (record == null) {
            System.out.println("No crime found with that ID");
            return;
        }

        System.out.println("Mark as solved? (y/n): ");
        String choice = input.next().toLowerCase();
        
        if (choice.equals("y")) {
            record.markAsSolved();
        } else if (choice.equals("n")) {
            record.markAsUnsolved();
        } else {
            System.out.println("Invalid input");
        }
    }

    // EFFECTS: displays all unsolved crimes
    private void displayCrimesToSolve() {
        List<CrimeRecord> unsolvedCrimes = crimeDatabase.getUnsolvedCrimes();

        if (unsolvedCrimes.isEmpty()) {
            System.out.println("No unsolved crimes found");
        } else {
            System.out.println("=== Unsolved Crimes ===");

            for (CrimeRecord u : unsolvedCrimes) {
                System.out.println(u);
            }
        }
    }

    // EFFECTS: save the crime database to file
    private void saveCrimeDatabase() {
        try {
            jsonWriter.open();
            jsonWriter.write(crimeDatabase);
            jsonWriter.close();
            System.out.println("Crime database saved to" + JSON_STORE);
        } catch (FileNotFoundException e) {
            System.out.println("Unable to write to file: " + JSON_STORE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads the crime database from file
    private void loadCrimeDatabase() {
        try {
            crimeDatabase = jsonReader.read();
            System.out.println("Crime Database loaded from" + JSON_STORE);
        } catch (IOException e) {
            System.out.println("Unable to load from file: " + JSON_STORE);
        }
    }

    // EFFECTS: exits the program
    private void quitApp() {
        System.out.println("\nThank you for using the Crime Management System");
        System.out.println("Have a great life!!");
    }
}
