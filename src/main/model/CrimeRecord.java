package model;

import java.time.LocalDate;

public class CrimeRecord {
    private static int nextCrimeId = 1;
    private int id;
    private String type;             // type of crime (e.g. theft, assault)
    private String location;         // the location of the crime
    private LocalDate date;          // date of the crime
    private String description;      // details about the crime
    private Boolean solved;          // Crime has solved or not solved


    /*
     * REQUIRES: type and location has non-zero length
     * EFFECTS:  initializes a new crime record with the given type,
     *           location, and date; description is set to an empty string;
     *           crimeId is a positive integer not assigned to any other crime;
     *           Crime is initially marked as unsolved.
     */
    public CrimeRecord(String type, String location, LocalDate date) {
        // stub
    }

    public String getType() {
        return "";
    }

    public String getLocation() {
        return "";
    }

    public LocalDate getDate() {
        return null;
    }

    public String getDescription() {
        return "";
    }

    public boolean isSolved() {
        return false;
    }

    public int getId() {
        return 0;
    }

    // MODIFIES: this
    // EFFECTS: set the description of the crime to the given description
    public void setDescription(String description) {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: marks the crime record as solved
    public void markAsSolved() {
        //stub
    }

    // MODIFIES: this
    // EFFECTS: marks the crime record as not solved
    public void markAsNotSolved() {
        //stub
    }

    // EFFECTS: returns true if the keyword is found in the type or location
    public boolean matchesSearch(String keyword) {
        return false;
    }


    // EFFECTS: returns a string representation of crime record
    @Override
    public String toString() {
        return "";
    }
}
