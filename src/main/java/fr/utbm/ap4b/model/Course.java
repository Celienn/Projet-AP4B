package fr.utbm.ap4b.model;

public final class Course {
    
    // public car final donc ne peut être changé + pas besoin de faire de getter
    
    public  final CourseType TYPE;
    public final int ID;
    public final int LENGTH;
    public final int OWNERID;
    public final Specialization SOURCE;
    public final Specialization TARGET;

    private static int count = 1;

    public Course(CourseType type, int lenght, int ownerId, Specialization source, Specialization target) {

        this.TYPE = type;
        this.ID = count++;
        this.LENGTH = lenght;
        this.OWNERID = ownerId;
        this.SOURCE = source;
        this.TARGET = target;

    }
 
}

// public record Course (CourseType type, int ID, int lenght, int ownerId, Specialization source, Specialization target) {}