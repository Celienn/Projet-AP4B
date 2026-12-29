package fr.utbm.ap4b.view;

import fr.utbm.ap4b.model.CourseType;

public class CourseCardViewData extends CardViewData {
    
    private final CourseType color;

    public CourseCardViewData(CourseType color, int uid) {

        super(uid); 

        this.color = color;
    }

    public CourseType getColor() {
        return this.color;
    }

}



    