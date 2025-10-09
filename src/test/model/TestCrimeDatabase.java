package model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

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
    public void testAddCrimeRecord() {
        listCrimes.addCrimeRecord(record1);
        assertEquals(1, listCrimes.getAllCrimes().size());
        assertEquals(record1, listCrimes.getAllCrimes().get(0));
        assertEquals("Robbery", listCrimes.getAllCrimes().get(0).getType());
    }

    @Test
    public void testAddCrimeRecordMultipleTimes() {
        listCrimes.addCrimeRecord(record1);
        listCrimes.addCrimeRecord(record2);
        assertEquals(2, listCrimes.getAllCrimes().size());
        listCrimes.addCrimeRecord(record3);
        assertEquals(3, listCrimes.getAllCrimes().size());
        assertEquals(record2, listCrimes.getAllCrimes().get(1));
    }

    @Test
    public void testSearchByType() {
        listCrimes.addCrimeRecord(record1);
        listCrimes.addCrimeRecord(record2);
        List<CrimeRecord> robberies = listCrimes.searchByKeyword("Robbery");
        assertEquals(1, robberies.size());
        assertTrue(robberies.contains(record1));
        assertFalse(robberies.contains(record2));
    }
}
