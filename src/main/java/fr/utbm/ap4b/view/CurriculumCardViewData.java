package fr.utbm.ap4b.view;

public class CurriculumCardViewData extends CardViewData {

    private final String courseAName;
    private final String courseBName;
    private final int points;
    private final boolean completed;

    public CurriculumCardViewData(int uid, String courseAName, String courseBName, int points, boolean completed) {
        super(uid);
        this.courseAName = courseAName;
        this.courseBName = courseBName;
        this.points = points;
        this.completed = completed;
    }

    public String getCourseAName() {
        return this.courseAName;
    }

    public String getCourseBName() {
        return this.courseBName;
    }

    public int getPoints() {
        return this.points;
    }

    public boolean isCompleted() {
        return this.completed;
    }
}
