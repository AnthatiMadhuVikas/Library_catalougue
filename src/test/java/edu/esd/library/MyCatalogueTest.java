package edu.esd.library;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class MyCatalogueTest {

    private static final String ISBN = "9780132350884";
    private final Book book = new Book(ISBN, "Clean Code", "Robert C. Martin", 2008);
    private Catalogue catalogue;

    @BeforeEach
    void setUp() {
        catalogue = new Catalogue();
    }

    @Test
    void rejectsZeroOrNegativeCopies() {
        assertThrows(IllegalArgumentException.class, () -> catalogue.addBook(book, 0));
        assertThrows(IllegalArgumentException.class, () -> catalogue.addBook(book, -1));
        assertThrows(BookNotFoundException.class, () -> catalogue.findByIsbn(ISBN));
    }

    @Test
    void failedDuplicateAddDoesNotChangeCopies() {
        catalogue.addBook(book, 2);
        assertThrows(DuplicateBookException.class, () -> catalogue.addBook(book, 5));
        assertEquals(2, catalogue.availableCopies(ISBN));
    }

    @Test
    void unknownIsbnThrowsEverywhere() {
        assertThrows(BookNotFoundException.class, () -> catalogue.findByIsbn("1111111111111"));
        assertThrows(BookNotFoundException.class, () -> catalogue.lendCopy("1111111111111"));
        assertThrows(BookNotFoundException.class, () -> catalogue.returnCopy("1111111111111"));
        assertThrows(BookNotFoundException.class, () -> catalogue.availableCopies("1111111111111"));
    }

    @Test
    void searchWithNoMatchReturnsEmptyList() {
        catalogue.addBook(book, 1);
        assertTrue(catalogue.searchByAuthor("nobody").isEmpty());
    }

    @Test
    void returningWhenAllCopiesOnShelfFails() {
        catalogue.addBook(book, 2);
        assertThrows(IllegalStateException.class, () -> catalogue.returnCopy(ISBN));
        catalogue.lendCopy(ISBN);
        catalogue.returnCopy(ISBN);
        assertThrows(IllegalStateException.class, () -> catalogue.returnCopy(ISBN));
        assertEquals(2, catalogue.availableCopies(ISBN));
    }

    @Test
    void lendingReducesCountByOne() {
        catalogue.addBook(book, 3);
        catalogue.lendCopy(ISBN);
        assertEquals(2, catalogue.availableCopies(ISBN));
    }
}
