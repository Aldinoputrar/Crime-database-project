package persistence;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.time.LocalDate;

import org.junit.Test;

import model.CrimeDatabase;
import model.CrimeRecord;

public class JsonWriterTest extends JsonTest {

    @Test
    void testWriterInvalidFile() {
        try {
            JsonWriter writer = new JsonWriter("./data/my\0illegal:fileName.json");
            writer.open();
            fail("IOException was expected");
        } catch (IOException e) {
            // pass
        }
    }

    @Test
    void testWriterEmptyCrimeDatabase() {
        try {
            CrimeDatabase db = new CrimeDatabase();
            JsonWriter writer = new JsonWriter("./data/testWriterEmptyCrimeDatabase.json");
            writer.open();
            writer.write(db);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterEmptyCrimeDatabase.json");
            db = reader.read();
            assertEquals(0, db.getAllCrimes().size());
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }

    @Test
    void testWriterGeneralCrimeDatabase() {
        try {
            CrimeDatabase db = new CrimeDatabase();

            CrimeRecord c1 = new CrimeRecord("Theft", "Vancouver", LocalDate.of(2024, 5, 10));
            c1.setDescription("Stolen Ipad");
            CrimeRecord c2 = new CrimeRecord("Homicide", "Burnaby", LocalDate.of(2023, 8, 22));
            c2.setDescription("Family Murder");
            c2.markAsSolved();

            db.addCrimeRecord(c1);
            db.addCrimeRecord(c2);

            JsonWriter writer = new JsonWriter("./data/testWriterGeneralCrimeDatabase.json");
            writer.open();
            writer.write(db);
            writer.close();

            JsonReader reader = new JsonReader("./data/testWriterGeneralCrimeDatabase.json");
            db = reader.read();
            assertEquals(2, db.getAllCrimes().size());

            checkCrimeRecord("Theft", "Vancouver", "Stolen bike", false, LocalDate.of(2024, 5, 10),
                    db.getAllCrimes().get(0));
            checkCrimeRecord("Homicide", "Burnaby", "Family Murder", true, LocalDate.of(2023, 8, 22),
                    db.getAllCrimes().get(1));
                    
        } catch (IOException e) {
            fail("Exception should not have been thrown");
        }
    }
}
