package fr.utbm.ap4b.view;

import java.util.List;

public class BoardViewData {

    private final List<SpecializationViewData> specializations;
    private final List<CourseViewData> courses;

    // List.copyOf() crée une copie en lecture seule, donc la vue ne peut pas
    // modifier les listes de données du model
    public BoardViewData(List<SpecializationViewData> specializations, List<CourseViewData> courses) {
        this.specializations = List.copyOf(specializations);
        this.courses = List.copyOf(courses);
    }

    public List<SpecializationViewData> getSpecializations() {
        return this.specializations;
    }

    public List<CourseViewData> getCourses() {
        return this.courses;
    }
}
