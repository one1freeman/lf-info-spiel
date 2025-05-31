package de.gmi.lkinfo.roguelike;

import de.gmi.lkinfo.roguelike.model.entities.Player;
import de.gmi.lkinfo.roguelike.view.GamePanel;

import javax.swing.*;

public class GameWindow extends JFrame
{
    private GamePanel gamePanel;
    private Player player;

    public GameWindow(Player player) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setTitle("Der zerbrochene Zeigestab");

        this.player = player;
        gamePanel = new GamePanel(this.player);
        this.add(gamePanel);

        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
    }

    public void update(){
        gamePanel.repaint();
    }
}
