package ui;

import model.CrimeDatabase;
import model.CrimeRecord;
import java.time.LocalDate;
import java.util.Scanner;

// Crime Records Management System
public class CrimeApp {
    private CrimeDatabase crimeDatabase;
    private Scanner input;

    // EFFECTS: creates an instance of the CrimeApp console ui system
    public CrimeApp() {
        runCrime();
    }

    // MODIFIES: this
    // EFFECTS: initializes the system 
    public void init() {
        crimeDatabase = new CrimeDatabase();
        input = new Scanner(System.in);
        input.useDelimiter("\r?\n|\r");
    }

    // MODIFIES: this
    // EFFECTS: processes the user input
    public void runCrime() {
        boolean keepRunning = true;
        String command = null;

        while (keepRunning) {
            displayMenu();
            command = input.next().toLowerCase();

            if(command.equals("q")) {
                keepRunning = false;
            } else {
                processCommand(command);
            }
        }

        System.out.println("\nGoodbye");
    }

    // MODIFIES: this
    // EFFECTS: process the user command
    private void processCommand(String inputCommand) {

        switch (inputCommand) {
                case "a":
                    addCrimeRecord();
                    break;
                case "v":
                    viewAllCrimes();
                    break;
                case "s":
                    searchCrimeByKeyword();
                    break;
                case "m":
                    markCrimeStatus();
                    break;
                case "u":
                    displayCrimesToSolve();
                    break;
                default:
                    System.out.println("Invalid input...");
            }
        }
    

    // EFFECTS: displays menu of options to user
    private void displayMenu() {
        System.out.println("\nSelect from: ");
        System.out.println("\ta -> add a new crime");
        System.out.println("\tv view all crimes");
        System.out.println("\t search crime by keyword");
        System.out.println("\tm -> mark crime status as solved/unsolved");
        System.out.println("\tu display unsolved crimes to solve");
        System.out.println("\tq -> quit");
    }

    // MODIFIES: this
    // EFFECTS: prompt the user for crime details and adds
    //          a new crime to the database
    private void addCrimeRecord() {
        System.out.println("Enter the crime type: ");
        String type = input.next();

        System.out.println("Enter location of the crime: ");
        String location = input.next();

        System.out.println("Enter date of crime (yyyy-mm-dd): ");
        String dateInput = input.next();
        LocalDate date = LocalDate.parse(dateInput);

        CrimeRecord crimeRecord = new CrimeRecord(type, location, date);
        crimeDatabase.addCrimeRecord(crimeRecord);

        System.out.println("Crime record added successfully!!");
    }

    // EFFECTS: displays all crime records in the crime database
    private void viewAllCrimes() {
        // stub
    }

    // EFFECTS: prompts the user for a type or location keyword
    // and displays all matching crime records
    private void searchCrimeByKeyword() {
        // stub
    }

    // MODIFIES: CrimeRecord
    // EFFECTS: prompts the user to update the crime status
    private void markCrimeStatus() {
        // stub
    }

    // EFFECTS: displays all unsolved crimes
    private void displayCrimesToSolve() {
        // stub
    }

    // EFFECTS: exits the program
    private void quitApp() {
        // stub
    }
}
