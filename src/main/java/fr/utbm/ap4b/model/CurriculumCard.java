package fr.utbm.ap4b.model;


public class CurriculumCard extends Card {
    private int id;
    private Specialization SpecializationA; // Objet ? Référence ? id ?
    private Specialization SpecializationB;
    private int points;

    public Specialization SpecializationA() {
        return this.SpecializationA;
    }

    public Specialization SpecializationB() {
        return this.SpecializationB;
    }

    public int getId() {
        return this.id;
    }

    public int getPoints() {
        return this.points;
    }

    private int returnCalculPoints() {
        // Faire une fonction qui renvoie le nombre de points en fonction de la distance entre 2 Specializations
        return 0;
    }

    public CurriculumCard(Specialization SpecializationA, Specialization SpecializationB) {
        this.SpecializationA = SpecializationA;
        this.SpecializationB = SpecializationB;
        this.points = returnCalculPoints();
    }

}