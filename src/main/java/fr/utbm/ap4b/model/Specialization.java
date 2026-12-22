package fr.utbm.ap4b.model;

public record Specialization(String name, int id) {
    private static int count = 1;

    public Specialization(String name) {
        this(name, count++);
    }
}