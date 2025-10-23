package persistence;

import static org.junit.jupiter.api.Assertions.assertEquals;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.CrimeRecord;

@ExcludeFromJacocoGeneratedReport
public class JsonTest {
    protected void checkCrimeRecord(String type, String location, String description,
    boolean isSolved, CrimeRecord record) {
        assertEquals(type, record.getType());
        assertEquals(location, record.getLocation());
        assertEquals(description, record.getDescription());
        assertEquals(isSolved, record.getSolvedStatus());
    }
}
