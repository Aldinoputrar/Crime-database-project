package persistence;

import java.io.FileNotFoundException;

// Represents a writer that writes JSON representation of CrimeDatabase to file
public class JsonWriter {
    
    // EFFECTS: constructs writer to write to destination file
    public JsonWriter() {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: opens writer; throws FileNotFoundException if destination file 
    //          cannot be opened
    public void open() throws FileNotFoundException {
        // stub
    }

    // MODIFIES: this
    // EFFECTS: writes JSON representation of crime database to file
    public void write() {

    }

    // MODIFIES: this
    // EFFECTS: closes writer
    public void close() {

    }

    // MODIFIES: this
    // EFFECTS: writes string to file
    public void saveToFile() {

    }
}
