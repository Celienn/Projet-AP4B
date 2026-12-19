package fr.utbm.ap4b.model;


// public class CurriculumCard {
//     private int id;
//     private int courseA;
//     private int courseB;

//     public int getCourseA() {
//         return this.courseA;
//     }

//     public int getCourseB() {
//         return this.courseB;
//     }

//     public int getId() {
//         return this.id;
//     }

//     public CurriculumCard(int courseA, int courseB) {
//         this.courseA = courseA;
//         this.courseA = courseB;
//     }

// }


public class CurriculumCard extends Card {
    private int id;
    private Specialization SpecializationA; // Objet ? Référence ? id ?
    private Specialization SpecializationB;

    public Specialization SpecializationA() {
        return this.SpecializationA;
    }

    public Specialization SpecializationB() {
        return this.SpecializationB;
    }

    public int getId() {
        return this.id;
    }

    public CurriculumCard(Specialization SpecializationA, Specialization SpecializationB) {
        this.SpecializationA = SpecializationA;
        this.SpecializationB = SpecializationB;
    }

}