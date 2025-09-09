

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import com.example.LibrarySystem;

public class LibrarySystemTest {
    
    private LibrarySystem library;

    @BeforeEach
    void setUp() {
        library = new LibrarySystem();
    }

    // -------------------------------
    // USER TESTS
    // -------------------------------
    
    @Test
    void testRegisterUser() {
        library.registerUser("Alice");
        assertTrue(library.isUserRegistered("Alice"));
    }

    @Test
    void testIsUserRegistered_NotRegistered() {
        assertFalse(library.isUserRegistered("Bob"));
    }

    // -------------------------------
    // BOOK TESTS
    // -------------------------------
    
    @Test
    void testAddBook() {
        library.addBook("Harry Potter");
        assertTrue(library.isBookAvailable("Harry Potter"));
    }

    @Test
    void testBorrowBook_Success() {
        library.registerUser("Alice");
        library.addBook("Harry Potter");
        
        boolean result = library.borrowBook("Alice", "Harry Potter");
        assertTrue(result);
        assertFalse(library.isBookAvailable("Harry Potter"));
    }

    @Test
    void testBorrowBook_UserNotRegistered() {
        library.addBook("Harry Potter");
        boolean result = library.borrowBook("Bob", "Harry Potter");
        assertFalse(result);
    }

    @Test
    void testBorrowBook_AlreadyBorrowed() {
        library.registerUser("Alice");
        library.addBook("Harry Potter");
        library.borrowBook("Alice", "Harry Potter");
        
        boolean result = library.borrowBook("Alice", "Harry Potter");
        assertFalse(result);
    }

    @Test
    void testReturnBook_Success() {
        library.registerUser("Alice");
        library.addBook("Harry Potter");
        library.borrowBook("Alice", "Harry Potter");
        
        boolean result = library.returnBook("Harry Potter");
        assertTrue(result);
        assertTrue(library.isBookAvailable("Harry Potter"));
    }

    @Test
    void testReturnBook_NotBorrowed() {
        library.addBook("Harry Potter");
        boolean result = library.returnBook("Harry Potter");
        assertFalse(result);
    }

    @Test
    void testReturnBook_NotExist() {
        boolean result = library.returnBook("Nonexistent Book");
        assertFalse(result);
    }
}
