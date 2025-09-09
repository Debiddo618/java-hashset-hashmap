package com.example;

import java.util.HashMap;
import java.util.HashSet;

public class LibrarySystem {
    // HashMap: Book title -> Availability (true = available, false = borrowed)
    private HashMap<String, Boolean> books;
    
    // HashSet: Registered users
    private HashSet<String> users;
    
    public LibrarySystem() {
        books = new HashMap<>();
        users = new HashSet<>();
    }
    
    // -------------------------------
    // USER MANAGEMENT
    // -------------------------------
    
    // Add a user to the system
    public void registerUser(String username) {
        // TODO: Add user to HashSet
    }
    
    // Check if a user is registered
    public boolean isUserRegistered(String username) {
        // TODO: Return true if user is in HashSet
        return false;
    }
    
    // -------------------------------
    // BOOK MANAGEMENT
    // -------------------------------
    
    // Add a book to the system (default: available)
    public void addBook(String title) {
        // TODO: Put book in HashMap with value = true
    }
    
    // Borrow a book if available
    public boolean borrowBook(String username, String title) {
        // TODO:
        // 1. Check if user is registered
        // 2. Check if book exists & is available
        // 3. If yes, mark book as borrowed (false) and return true
        return false;
    }
    
    // Return a borrowed book
    public boolean returnBook(String title) {
        // TODO: If book exists and is borrowed, mark it as available again
        return false;
    }
    
    // Check availability of a book
    public boolean isBookAvailable(String title) {
        // TODO: Return true if book exists and value == true
        return false;
    }
    
    // -------------------------------
    // DEBUGGING / PRINTING
    // -------------------------------
    
    // Print all books and their status
    public void printBooks() {
        // TODO: Loop through HashMap and print title + availability
    }
    
    // Print all registered users
    public void printUsers() {
        // TODO: Loop through HashSet and print all users
    }
    
    // -------------------------------
    // MAIN METHOD FOR TESTING
    // -------------------------------
    
    public static void main(String[] args) {
        LibrarySystem library = new LibrarySystem();
        
        // Example usage (after you implement methods):
        // library.registerUser("Alice");
        // library.addBook("Harry Potter");
        // library.borrowBook("Alice", "Harry Potter");
        // library.printBooks();
    }
}
