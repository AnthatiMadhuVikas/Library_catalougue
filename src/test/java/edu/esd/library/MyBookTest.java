package edu.esd.library;

import org.junit.jupiter.api.Test;

import java.time.Year;

import static org.junit.jupiter.api.Assertions.*;

class MyBookTest {

    private static final String ISBN = "9780134685991";

    @Test
    void rejectsNullIsbn() {
        assertThrows(IllegalArgumentException.class, () -> new Book(null, "T", "A", 2000));
    }

    @Test
    void rejectsFourteenDigitIsbn() {
        assertThrows(IllegalArgumentException.class, () -> new Book("97801346859910", "T", "A", 2000));
    }

    @Test
    void rejectsNonDigitIsbn() {
        assertThrows(IllegalArgumentException.class, () -> new Book("978013468599X", "T", "A", 2000));
    }

    @Test
    void rejectsNullAndBlankTitleOrAuthor() {
        assertThrows(IllegalArgumentException.class, () -> new Book(ISBN, null, "A", 2000));
        assertThrows(IllegalArgumentException.class, () -> new Book(ISBN, "", "A", 2000));
        assertThrows(IllegalArgumentException.class, () -> new Book(ISBN, "T", null, 2000));
        assertThrows(IllegalArgumentException.class, () -> new Book(ISBN, "T", "  ", 2000));
    }

    @Test
    void rejectsFutureYearButAcceptsCurrentYear() {
        int now = Year.now().getValue();
        assertThrows(IllegalArgumentException.class, () -> new Book(ISBN, "T", "A", now + 1));
        assertEquals(now, new Book(ISBN, "T", "A", now).getYear());
    }

    @Test
    void equalsHandlesNullAndOtherTypes() {
        Book b = new Book(ISBN, "T", "A", 2000);
        assertNotEquals(null, b);
        assertNotEquals("string", b);
        assertEquals(b, b);
    }

    @Test
    void toStringShowsIsbnAndTitle() {
        String s = new Book(ISBN, "Effective Java", "A", 2000).toString();
        assertTrue(s.contains(ISBN));
        assertTrue(s.contains("Effective Java"));
    }
}
