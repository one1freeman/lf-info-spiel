package de.gmi.lkinfo.roguelike;

import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.ImageIcon;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.KeyStroke;

import de.gmi.lkinfo.roguelike.model.entities.Player;
import de.gmi.lkinfo.roguelike.model.levels.Room;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;
import de.gmi.lkinfo.roguelike.util.Mathe;
import de.gmi.lkinfo.roguelike.view.AbstractPanel;
import de.gmi.lkinfo.roguelike.view.EndPanel;
import de.gmi.lkinfo.roguelike.view.GamePanel;
import de.gmi.lkinfo.roguelike.view.MenuPanel;

public class GameWindow extends JFrame
{
    private GamePanel gamePanel;
    private MenuPanel menuPanel;
    private EndPanel endPanel;
    private AbstractPanel currentPanel;
    private Player player = null;
    private Room room = null;
    private boolean running = true;
    private boolean gameOver = false;
    private int waves = -1;

    public GameWindow() {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        DisplaySpecs.setResolution(gd.getDisplayMode().getHeight());
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setUndecorated(true);
        this.setTitle("The most epic game of all time implementing next-gen AI supercharging");

        setupKeyBindings();
        
        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
        ImageIcon img = new ImageIcon("src/main/java/de/gmi/lkinfo/roguelike/graphics/icon.png");
        setIconImage(img.getImage());
        this.setExtendedState(this.getExtendedState()|JFrame.MAXIMIZED_BOTH);
        //gd.setFullScreenWindow(this);
    }

    private void initializePanels() {
        gamePanel = new GamePanel(this.player, this.room);
        menuPanel = new MenuPanel(this);
        showGamePanel();
    }

    private void setupKeyBindings() {
        InputMap inputMap = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getRootPane().getActionMap();

        inputMap.put(KeyStroke.getKeyStroke("ESCAPE"), "toggleMenu");
        actionMap.put("toggleMenu", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                if(!gameOver){
                    if (currentPanel == gamePanel) {
                        showMenuPanel();
                    } else {
                        showGamePanel();
                    }
                }
            }
        });
    }

    public void showGamePanel() {
        running = true;
        switchToPanel(gamePanel);
    }

    public void showMenuPanel() {
        switchToPanel(menuPanel);
        running = false;
    }

    public void showEndPanel(){
        running = false;
        switchToPanel(endPanel);
    }

    private void switchToPanel(AbstractPanel newPanel) {
        if (currentPanel != null) {
            this.remove(currentPanel);
        }

        currentPanel = newPanel;
        this.add(currentPanel);

        this.revalidate();
        this.repaint();

        currentPanel.requestFocusInWindow();

        this.pack();
    }

    public void update() {
        if (room != null){
            if (!gameOver){
                if (player.getHealth() <= 0){
                    endPanel  = new EndPanel(this);
                    gameOver = true;
                    showEndPanel();
                }
            }
            if (room.getEnemyCount() == 0){
                waves++;
                for (int i = 0; i <= waves; i++){
                room.buildEnemy(Mathe.randomThreshold(0, DisplaySpecs.getWidth()), Mathe.randomThreshold(0, DisplaySpecs.getHeight()));
                }
            }
            currentPanel.update();
        }
    }

    public boolean isGameActive() {
        return currentPanel == gamePanel;
    }

    public boolean isMenuActive() {
        return currentPanel == menuPanel;
    }

    public boolean isEndActive() {
        return currentPanel == endPanel;
    }

    public void updateFPS(int fps) {
        this.gamePanel.updateFPS(fps);
    }

    public boolean getGameOver(){
        return gameOver;
    }

    public boolean getRunning(){
        return running;
    }

    public int getWaves(){
        return waves;
    }

    public void setNew(Player player, Room room){
        this.player = player;
        this.room = room;
        waves = -1;
        gameOver = false;
        initializePanels();
    }
}
