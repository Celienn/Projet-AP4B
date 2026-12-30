package fr.utbm.ap4b;

import fr.utbm.ap4b.model.Game;
import fr.utbm.ap4b.view.GameGUI;
import fr.utbm.ap4b.controller.GameController;


public class Main {
    public static void main(String[] args) {
        System.out.println("Hello new world !");

        Game model = new Game();
        GameGUI view = new GameGUI();
        GameController controller = new GameController(model, view);

        // System.out.println();

    }
}