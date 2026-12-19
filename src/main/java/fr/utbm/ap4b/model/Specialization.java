package fr.utbm.ap4b.model;

public final class Specialization {
    private final String NAME;
    private final int ID;
    private static int count = 1;

    public Specialization(String name) {

        this.NAME = name;
        this.ID = count++;
    }

    public String getName() {
        return this.NAME;
    }
    
    public int getId() {
        return this.ID;
    }
 
}

