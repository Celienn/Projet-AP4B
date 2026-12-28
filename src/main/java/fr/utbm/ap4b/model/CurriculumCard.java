package fr.utbm.ap4b.model;


public class CurriculumCard extends Card {
    private int id;
    private Specialization SpecializationA;
    private Specialization SpecializationB;
    private int points;

    public Specialization getSpecializationA() {
        return this.SpecializationA;
    }

    public Specialization getSpecializationB() {
        return this.SpecializationB;
    }

    public int getId() {
        return this.id;
    }

    public int getPoints() {
        return this.points;
    }

    public CurriculumCard(int id, Specialization SpecializationA, Specialization SpecializationB, int points) {
        this.id = id;
        this.SpecializationA = SpecializationA;
        this.SpecializationB = SpecializationB;
        this.points = points;
    }

}