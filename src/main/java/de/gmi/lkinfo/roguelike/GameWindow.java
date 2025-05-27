package de.gmi.lkinfo.roguelike;

import de.gmi.lkinfo.roguelike.keyhandler.MenuKeyListener;
import de.gmi.lkinfo.roguelike.model.Player;
import de.gmi.lkinfo.roguelike.panels.GamePanel;

import javax.swing.*;

public class GameWindow extends JFrame {
    GamePanel gamePanel;

    MenuKeyListener keyH;
    Player player;

    public GameWindow(Player player) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setTitle("Der zerbrochene Zeigestab");

        this.player = player;
        keyH = new MenuKeyListener();

        gamePanel = new GamePanel(player);
        this.add(gamePanel);

        this.pack();

        this.setLocationRelativeTo(null);
        this.setVisible(true);
        this.addKeyListener(keyH);
        this.setFocusable(true);
    }

    public void update(){
        if(keyH.escPressed){
            // switch panels
            System.out.println("panel switch");
        }
    
    }
}
