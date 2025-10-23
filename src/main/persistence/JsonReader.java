package persistence;

import java.io.IOException;

import org.json.JSONObject;

import model.CrimeDatabase;

// Represents a reader that reads CrimeDatabase from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        // stub
    }

    // EFFECTS: reads CrimeDatabase from file and returns it;
    //          throws IOException if an error happens reading data from file
    public CrimeDatabase read() throws IOException {
        return null;
    }

    // EFFECTS: reads source file as string and returns it
    public String readFile(String source) throws IOException {
        return "";
    }

    // EFFECTS: parses crime database from JSON object and returns it
    private CrimeDatabase parseCrimeDatabase(JSONObject jsonObject) {
        return null;
    }

    // MODIFIES: db
    // EFFECTS: parses crime records from JSON object and adds them to crime db
    private void addCrimes(CrimeDatabase db, JSONObject jsonObject) {
        // stub
    }

    // MODIFIES: db
    // EFFECTS: parses a single (crime) record from JSON Object and adds it to db
    private void addCrime(CrimeDatabase db, JSONObject jsonObject) {
        // stub
    }
}
