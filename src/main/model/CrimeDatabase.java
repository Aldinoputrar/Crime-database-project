package model;

import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

// Represents a database that stores and manage crime records
public class CrimeDatabase {
    private List<CrimeRecord> records;

    /*
     * EFFECTS: creates an empty crime database with no crime records
     */
    public CrimeDatabase() {
        records = new ArrayList<>();
    }

    // MODIFIES: this
    // EFFECTS: add a crime record to the database
    public void addCrimeRecord(CrimeRecord record) {
        records.add(record);
    } 

    // EFFECTS: returns a list of all crime records
    public List<CrimeRecord> getAllCrimes() {
        return records;
    }

    // EFFECTS: returns a list of crimes which the type or location 
    //          contains the given keyword
    public List<CrimeRecord> searchByKeyword(String keyword) {
        List<CrimeRecord> result = new ArrayList<>();
        for (CrimeRecord crime : records) {
            if (crime.matchesSearch(keyword)) {
                result.add(crime);
            }
        }

        return result;
    }
    
    // EFFECTS: returns a list of crimes that has been solved
    public List<CrimeRecord> getSolvedCrimes() {
        List<CrimeRecord> solved = new ArrayList<>();
        for (CrimeRecord crime : records) {
            if (crime.getSolvedStatus()) {
                solved.add(crime);
            }
        }

        return solved;
    }

    // EFFECTS: returns a list of crimes that has not been solved
    public List<CrimeRecord> getUnsolvedCrimes() {
        List<CrimeRecord> unsolved = new ArrayList<>();
        for (CrimeRecord crime : records) {
            if (!crime.getSolvedStatus()) {
                unsolved.add(crime);
            }
        }

        return unsolved;
    }

    // EFFECTS: returns a crime record with the given id that exists in database;
    //          returns the record if founded, otherwise return null
    public CrimeRecord findById(int id) {
        for (CrimeRecord crime : records) {
            if (crime.getId() == id) {
                return crime;
            }
        }

        return null;
    }

    public JSONObject toJson() {
        JSONObject json = new JSONObject();
        JSONArray jsonArray = new JSONArray();
        for (CrimeRecord record : records) {
            jsonArray.put(record.toJson());
        }
        json.put("records", jsonArray);
        return json;
    }
}
