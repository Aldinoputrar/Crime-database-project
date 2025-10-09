package model;

import java.util.List;

// Represents a database that stores and manage crime records
public class CrimeDatabase {
    private List<CrimeRecord> records;

    /*
     * EFFECTS: creates an empty crime database with no crime records
     */
    public CrimeDatabase() {
        //stub
    }

    public void addCrimeRecord(CrimeRecord record) {
        //stub
    } 

    // EFFECTS: returns a list of all crime records
    public List<CrimeRecord> getAllCrimes() {
        return null;
    }

    // EFFECTS: returns a list of crimes which the type or location 
    //          contains the given keyword
    public List<CrimeRecord> searchByKeyword(String keyword) {
        return null;
    }
    
    // EFFECTS: returns a list of crimes that has been solved
    public List<CrimeRecord> getSolvedCrimes() {
        return null;
    }

    // EFFECTS: returns a list of crimes that has not been solved
    public List<CrimeRecord> getUnsolvedCrimes() {
        return null;
    }

    // EFFECTS: returns a crime record with the given id that exists in database;
    //          returns the record if founded, otherwise return null
    public CrimeRecord findById(int id) {
        return null;
    }
}
