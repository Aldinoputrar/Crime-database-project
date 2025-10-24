package persistence;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.LocalDate;
import java.util.stream.Stream;

import org.json.JSONArray;
import org.json.JSONObject;

import model.CrimeDatabase;
import model.CrimeRecord;

// Represents a reader that reads CrimeDatabase from JSON data stored in file
public class JsonReader {
    private String source;

    // EFFECTS: constructs reader to read from source file
    public JsonReader(String source) {
        this.source = source;
    }

    // EFFECTS: reads CrimeDatabase from file and returns it;
    //          throws IOException if an error happens reading data from file
    public CrimeDatabase read() throws IOException {
        String jsonData = readFile(source);
        JSONObject jsonObject = new JSONObject(jsonData);
        return parseCrimeDatabase(jsonObject);
    }

    // EFFECTS: reads source file as string and returns it
    private String readFile(String source) throws IOException {
        StringBuilder contentBuilder = new StringBuilder();

        try (Stream<String> stream = Files.lines(Paths.get(source), StandardCharsets.UTF_8)) {
            stream.forEach(s -> contentBuilder.append(s));
        }

        return contentBuilder.toString();
    }

    // EFFECTS: parses crime database from JSON object and returns it
    private CrimeDatabase parseCrimeDatabase(JSONObject jsonObject) {
        CrimeDatabase db = new CrimeDatabase();
        addCrimes(db, jsonObject);
        return db;
    }

    // MODIFIES: db
    // EFFECTS: parses crime records from JSON object and adds them to crime db
    private void addCrimes(CrimeDatabase db, JSONObject jsonObject) {
        JSONArray jsonArray = jsonObject.getJSONArray("records");
        for (Object json : jsonArray) {
            JSONObject nextRecord = (JSONObject) json;
            addCrime(db, nextRecord);
        }
    }

    // MODIFIES: db
    // EFFECTS: parses a single (crime) record from JSON Object and adds it to db
    private void addCrime(CrimeDatabase db, JSONObject jsonObject) {
        String type = jsonObject.getString("type");
        String location = jsonObject.getString("location");
        LocalDate date = LocalDate.parse(jsonObject.getString("date"));
        boolean solved = jsonObject.getBoolean("solved");
        String description = jsonObject.getString("description");

        CrimeRecord record = new CrimeRecord(type, location, date);
        record.setDescription(description);
        if (solved) {
            record.markAsSolved();
        }

        db.addCrimeRecord(record);
    }
}
