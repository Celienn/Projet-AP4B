package fr.utbm.ap4b.view;

public abstract class CardViewData {

    // Identifiant unique pour chaque carte, ce qui va fourni par le contrôleur
    private final int uid;

    public CardViewData(int uid) {
        this.uid = uid;
    }

    public int getUid() {
        return this.uid;
    }
}