package app.controllers;

public class FootballNotFoundException extends RuntimeException {
    public FootballNotFoundException(Long id) {
        super("Could not find football item with ID: " + id);
    }
}