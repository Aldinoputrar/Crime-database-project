package model;

import java.time.LocalDate;

import org.json.JSONObject;

import persistence.Writable;

// Represents a crime record with an id, type, location, date, description, and solved status
public class CrimeRecord implements Writable {
    private static int nextCrimeId = 1;
    private int id;                  // Unique id each crime record
    private String type;             // type of crime (e.g. theft, assault)
    private String location;         // the location of the crime
    private LocalDate date;          // date of the crime
    private String description;      // details about the crime
    private Boolean isSolved;        // Crime has solved or not solved


    /*
     * REQUIRES: type and location has non-zero length
     * EFFECTS:  initializes a new crime record with the given type,
     *           location, and date; description is set to an empty string;
     *           crimeId is a positive integer not assigned to any other crime;
     *           Crime is initially marked as unsolved.
     */
    public CrimeRecord(String type, String location, LocalDate date) {
        id = nextCrimeId++;
        this.type = type;
        this.location = location;
        this.date = date;
        this.description = "";
        this.isSolved = false;
    }

    // EFFECTS: returns the type of the crime
    public String getType() {
        return type;
    }

    // EFFECTS: returns the location of the crime
    public String getLocation() {
        return location;
    }

    // EFFECTS: returns the date of the crime
    public LocalDate getDate() {
        return date;
    }

    // EFFECTS: returns the description of the crime
    public String getDescription() {
        return description;
    }

    // EFFECTS: returns the status of the crime
    public boolean getSolvedStatus() {
        return isSolved;
    }

    // EFFECTS: returns the unique id of the crime
    public int getId() {
        return id;
    }

    // MODIFIES: this
    // EFFECTS: set the description of the crime to the given description
    public void setDescription(String description) {
        this.description = description;
        EventLog.getInstance().logEvent(
            new Event("Description is added to Crime: ID " + id));
    }

    // MODIFIES: this
    // EFFECTS: marks the crime record as solved
    public void markAsSolved() {
        isSolved = true;
        EventLog.getInstance().logEvent(
            new Event("Crime marked as solved: ID " + id));
    }

    // MODIFIES: this
    // EFFECTS: marks the crime record as not solved
    public void markAsUnsolved() {
        isSolved = false;
    }

    // EFFECTS: returns true if the keyword is found in the type or location or description
    public boolean matchesSearch(String keyword) {
        String lowKeyword = keyword.toLowerCase();
        return type.toLowerCase().contains(lowKeyword) 
            || location.toLowerCase().contains(lowKeyword)
            || description.toLowerCase().contains(lowKeyword);
    }

    // EFFECTS: returns a string representation of crime record
    @Override
    public String toString() {
        String status;
        if (isSolved) {
            status = "Solved";
        } else {
            status = "Unsolved";
        }

        return "[id = " + id + " | type = " + type + " | Location = " + location 
            + " | date = " + date + " | status = " + status + "]";
    }

    // EFFECTS: returns a string representation of description/details of the crime
    public String getFullDetails() {
        return toString() + "\nDescription: " + description;
    }

    // EFFECTS: returns this crime record as JSON object 
    @Override
    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        json.put("type", type);
        json.put("location", location);
        json.put("description", description);
        json.put("solved", isSolved);
        json.put("date", date.toString());
        return json;
    }
}
