package model;

import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TestCrimeRecord {
    private CrimeRecord record1;
    private CrimeRecord record2;
    private LocalDate date1;
    private LocalDate date2;
    
    @BeforeEach
    void runBefore() {
        date1 = LocalDate.of(2025, 10, 3);
        date2 = LocalDate.of(2024, 10, 3);
        record1 = new CrimeRecord("robbery", "Vancouver", date1);
        record2 = new CrimeRecord("homicide", "Burnaby", date2);
    }

    @Test
    void testConstructor() {
        assertEquals("robbery", record1.getType());
    }
}
