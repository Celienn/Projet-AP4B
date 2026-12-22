package fr.utbm.ap4b.model;

public record Course(CourseType type, int id, int length, int ownerId, Specialization source, Specialization target) {
    private static int count = 1; 

    public Course(CourseType type, int length, int ownerId, Specialization source, Specialization target) {
        this(type, count++, length, ownerId, source, target);
    }
}