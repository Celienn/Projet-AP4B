package fr.utbm.ap4b.view;

public class PlayerViewData {

    private final int id;
    private final String name;
    private final int score;
    private final int pawnsRemaining;

    public PlayerViewData(int id, String name, int score, int pawnsRemaining) {
        this.id = id;
        this.name = name;
        this.score = score;
        this.pawnsRemaining = pawnsRemaining;
    }

    public int getId() {
        return this.id;
    }

    public String getName() {
        return this.name;
    }

    public int getScore() {
        return this.score;
    }

    public int getPawnsRemaining() {
        return this.pawnsRemaining;
    }
}
