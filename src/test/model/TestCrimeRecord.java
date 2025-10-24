package model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class TestCrimeRecord {
    private CrimeRecord record1;
    private CrimeRecord record2;
    private LocalDate date1;
    private LocalDate date2;
    
    @BeforeEach
    void runBefore() {
        date1 = LocalDate.of(2025, 10, 3);
        date2 = LocalDate.of(2024, 10, 3);
        record1 = new CrimeRecord("Robbery", "Vancouver", date1);
        record2 = new CrimeRecord("Homicide", "Burnaby", date2);
    }

    @Test
    void testConstructor() {
        assertEquals("Robbery", record1.getType());
        assertEquals("Vancouver", record1.getLocation());
        assertEquals(date1, record1.getDate());
        assertEquals("", record1.getDescription());
        assertEquals("Burnaby", record2.getLocation());
        assertEquals(date2, record2.getDate());
        assertFalse(record2.getSolvedStatus());
        assertTrue(record2.getId() != record1.getId());
    }

    @Test
    void testSetDescription() {
        record1.setDescription("Robbery in ScotiaBank at UBC");
        assertEquals("Robbery in ScotiaBank at UBC", record1.getDescription());

        record2.setDescription("Murder in Metrotown Apple Store");
        assertEquals("Murder in Metrotown Apple Store", record2.getDescription());
    }

    @Test
    void testMarkAsSolved() {
        record1.markAsSolved();
        assertTrue(record1.getSolvedStatus());
        record2.markAsSolved();
        assertTrue(record2.getSolvedStatus());
    }

    @Test
    void testMarkAsSolvedMultipleTimes() {
        record1.markAsSolved();
        assertTrue(record1.getSolvedStatus());
        record1.markAsUnsolved();
        assertFalse(record1.getSolvedStatus());
        record1.markAsUnsolved();
        assertFalse(record1.getSolvedStatus());
        record1.markAsSolved();
        record1.markAsSolved();
        assertTrue(record1.getSolvedStatus());
    }

    @Test
    void testMarkAsUnsolved() {
        record1.markAsUnsolved();
        assertFalse(record1.getSolvedStatus());
        record2.markAsUnsolved();
        assertFalse(record2.getSolvedStatus());
    }

    @Test
    void testMarkAsUnsolvedMultipleTimes() {
        record2.markAsUnsolved();
        assertFalse(record2.getSolvedStatus());
        record2.markAsSolved();
        assertTrue(record2.getSolvedStatus());
        record2.markAsSolved();
        assertTrue(record2.getSolvedStatus());
        record2.markAsUnsolved();
        assertFalse(record2.getSolvedStatus());
    }

    @Test 
    void testMatchedSearchByType() {
        assertTrue(record1.matchesSearch("ROBB"));
        assertTrue(record1.matchesSearch("robbery"));
        assertTrue(record2.matchesSearch("HOMI"));
        assertFalse(record2.matchesSearch("home"));
    }

    @Test
    void testMatchesSearchByLoc() {
        assertTrue(record2.matchesSearch("BURN"));
        assertTrue(record2.matchesSearch("BUrnab"));
        assertTrue(record1.matchesSearch("Vancou"));
        assertFalse(record1.matchesSearch("Vannc"));
    }

    @Test
    void testToString() {
        String s1 = record1.toString();
        assertTrue(s1.contains("Robbery"));
        assertTrue(s1.contains("Vancouver"));
        
        record1.markAsSolved();
        String s2 = record1.toString();
        assertTrue(s2.contains("Solved"));
    }
    
    @Test
    void testGetFullDetails() {
        record1.setDescription("Bank robbery near UBC");
        String details = record1.getFullDetails();

        assertTrue(details.contains("Bank"));
        assertTrue(details.contains("2025"));
        assertTrue(details.contains("UBC"));
        assertTrue(details.contains("Unsolved"));
    }

    @Test
    void testToJson() {
        record1.setDescription("Robbery in ScotiaBank");
        record1.markAsSolved();

        JSONObject json = record1.toJson();

        assertEquals("Robbery", json.getString("type"));
        assertEquals("Vancouver", json.getString("location"));
        assertEquals("Robbery in ScotiaBank", json.getString("description"));
        assertEquals(date1.toString(), json.getString("date"));
        assertTrue(json.getBoolean("solved"));
    }
}
