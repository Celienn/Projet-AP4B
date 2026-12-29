package fr.utbm.ap4b.view;

public class SpecializationViewData {

    private final int uid;
    private final String name;
    private final int x;
    private final int y;

    public SpecializationViewData(int uid, String name, int x, int y) {
        this.uid = uid;
        this.name = name;
        this.x = x;
        this.y = y;
    }

    public int getUid() {
        return this.uid;
    }

    public String getName() {
        return this.name;
    }

    public int getX() {
        return this.x;
    }

    public int getY() {
        return this.y;
    }
}
