package fr.utbm.ap4b.model;


public class CourseCard extends Card {
    private CourseType color;

    public CourseCard(String type) {
        this.color = CourseType.valueOf(type.trim().toUpperCase());
    }

    public CourseType getColor() {
        return this.color;
    }

}


