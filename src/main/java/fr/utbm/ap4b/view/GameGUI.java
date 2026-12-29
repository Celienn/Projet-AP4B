package fr.utbm.ap4b.view;

import java.io.*;
import javax.swing.*;

public class GameGUI extends JFrame {
    
    void test2() {
        setTitle("AP4B");

        // create button
        JButton button = new JButton("click");

        button.setBounds(165, 135, 115, 55);
        
        // adding button on frame
        add(button);

        setSize(500, 500);
        setLayout(null);
        setVisible(true);
        setLocationRelativeTo(null); // Centre la fenêtre à l'écran

        // setting close operation
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
    
    public static void main(String[] args)
    {
        GameGUI a = new GameGUI();
        a.test2();
    }
}