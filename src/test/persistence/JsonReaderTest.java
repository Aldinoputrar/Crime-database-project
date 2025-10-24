package persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.CrimeDatabase;
import model.CrimeRecord;

@ExcludeFromJacocoGeneratedReport
public class JsonReaderTest extends JsonTest {

    @Test
    void testReaderNonExistentFile() {
        JsonReader reader = new JsonReader("./data/nonExistentFile.json");
        try {
            CrimeDatabase db = reader.read();
            fail("IOException expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testReaderEmptyCrimeDatabase() {
        JsonReader reader = new JsonReader("./data/testReaderEmptyCrimeDatabase.json");
        try {
            CrimeDatabase db = reader.read();
            assertEquals(0, db.getAllCrimes().size());
        } catch (IOException e) {
            fail("Could not read from file");
        }
    }

    @Test
    void testReaderGeneralCrimeDatabase() {
        JsonReader reader = new JsonReader("./data/testReaderGeneralCrimeDatabase.json");
        try {
            CrimeDatabase db = reader.read();
            List<CrimeRecord> records = db.getAllCrimes();
            assertEquals(2, records.size());
            checkCrimeRecord("Theft","Vancouver", "Stolen Ipad", false, LocalDate.of(2024, 5, 10), records.get(0));
            checkCrimeRecord("Homicide", "Burnaby", "Family Murder", true, LocalDate.of(2023, 8, 22), records.get(1));
        } catch (IOException e) {
            fail("Could not read from file");
        }
    }
}
