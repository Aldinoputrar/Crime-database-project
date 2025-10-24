package model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class TestCrimeDatabase {
    private CrimeDatabase listCrimes;
    private CrimeRecord record1;
    private CrimeRecord record2;
    private CrimeRecord record3;

    @BeforeEach
    void runBefore() {
        listCrimes = new CrimeDatabase();
        record1 = new CrimeRecord("Robbery", "Downtown", LocalDate.of(2025, 10, 2));
        record2 = new CrimeRecord("Homicide", "Main Street", LocalDate.of(2024, 8, 16));
        record3 = new CrimeRecord("Theft","Vancouver", LocalDate.of(2023, 6, 10));
    }

    @Test
    void testAddCrimeRecord() {
        listCrimes.addCrimeRecord(record1);
        assertEquals(1, listCrimes.getAllCrimes().size());
        assertEquals(record1, listCrimes.getAllCrimes().get(0));
        assertEquals("Robbery", listCrimes.getAllCrimes().get(0).getType());
    }

    @Test
    void testAddCrimeRecordMultipleTimes() {
        listCrimes.addCrimeRecord(record1);
        listCrimes.addCrimeRecord(record2);
        assertEquals(2, listCrimes.getAllCrimes().size());
        listCrimes.addCrimeRecord(record3);
        assertEquals(3, listCrimes.getAllCrimes().size());
        assertEquals(record2, listCrimes.getAllCrimes().get(1));
    }

    @Test
    void testSearchByType() {
        listCrimes.addCrimeRecord(record1);
        listCrimes.addCrimeRecord(record2);
        List<CrimeRecord> robberies = listCrimes.searchByKeyword("Robbery");
        assertEquals(1, robberies.size());
        assertTrue(robberies.contains(record1));
        assertFalse(robberies.contains(record2));
    }

    @Test
    void testSearchByLoc() {
        listCrimes.addCrimeRecord(record1);
        listCrimes.addCrimeRecord(record2);
        listCrimes.addCrimeRecord(record3);
        List<CrimeRecord> downtownCrimes = listCrimes.searchByKeyword("Downtown");
        assertEquals(1, downtownCrimes.size());
        assertTrue(downtownCrimes.contains(record1));
        assertFalse(downtownCrimes.contains(record3));
    }

    @Test
    void testGetSolvedCrimes() {
        listCrimes.addCrimeRecord(record1);
        listCrimes.addCrimeRecord(record2);
        listCrimes.addCrimeRecord(record3);

        listCrimes.getAllCrimes().get(0).markAsSolved();
        listCrimes.getAllCrimes().get(2).markAsSolved();

        List<CrimeRecord> solvedCrimes = listCrimes.getSolvedCrimes();
        assertEquals(2, solvedCrimes.size());
        assertTrue(solvedCrimes.contains(record1));
        assertFalse(solvedCrimes.contains(record2));
        assertTrue(solvedCrimes.get(1).getSolvedStatus());
    }

    @Test
    void testGetUnsolvedCrimes() {
        listCrimes.addCrimeRecord(record1);
        listCrimes.addCrimeRecord(record2);
        listCrimes.addCrimeRecord(record3);

        listCrimes.getAllCrimes().get(0).markAsUnsolved();
        listCrimes.getAllCrimes().get(1).markAsUnsolved();
        listCrimes.getAllCrimes().get(2).markAsSolved();

        List<CrimeRecord> unsolvedCrimes = listCrimes.getUnsolvedCrimes();
        assertEquals(2, unsolvedCrimes.size());
        assertTrue(unsolvedCrimes.contains(record1));
        assertTrue(unsolvedCrimes.contains(record2));
        assertFalse(unsolvedCrimes.contains(record3));
        assertFalse(unsolvedCrimes.get(0).getSolvedStatus());
    }

    @Test
    void testFindById() {
        listCrimes.addCrimeRecord(record1);
        listCrimes.addCrimeRecord(record2);
        listCrimes.addCrimeRecord(record3);

        assertEquals(record1, listCrimes.findById(record1.getId()));
        assertEquals(record3, listCrimes.findById(record3.getId()));
        assertNull(listCrimes.findById(101));
    }

    @Test
    void testToJsonAndRecordsToJson() {
        record1.setDescription("Bank Robbery");
        record2.setDescription("Downtown Homicide");
        listCrimes.addCrimeRecord(record1);
        listCrimes.addCrimeRecord(record2);

        JSONObject json = listCrimes.toJson();

        assertTrue(json.has("records"));
        JSONArray jsonArray = json.getJSONArray("records");
        assertEquals(2, jsonArray.length());

        JSONObject jsonCrime1 = jsonArray.getJSONObject(0);
        assertEquals("Robbery", jsonCrime1.getString("type"));
        assertEquals("Downtown", jsonCrime1.getString("location"));
        assertEquals("Bank Robbery", jsonCrime1.getString("description"));
    }
}
