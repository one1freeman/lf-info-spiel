package de.gmi.lkinfo.roguelike;

import de.gmi.lkinfo.roguelike.panels.GamePanel;

import javax.swing.*;

public class GameWindow extends JFrame {
    GamePanel gamePanel;
    public GameWindow() {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setTitle("Der zerbrochene Zeigestab");

        gamePanel = new GamePanel();
        this.add(gamePanel);

        this.pack();

        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }
}
