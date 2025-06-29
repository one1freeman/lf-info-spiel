package de.gmi.lkinfo.roguelike;

import java.awt.Toolkit;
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
import de.gmi.lkinfo.roguelike.util.GameBoundaries;
import de.gmi.lkinfo.roguelike.util.Mathematics;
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
        int screenHeight = (int)Toolkit.getDefaultToolkit().getScreenSize().getHeight();
        DisplaySpecs.setResolution(screenHeight);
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
    }

    /** 
     * Init Panels und zeigt Spiel-Panel an
     */
    private void initializePanels() {
        gamePanel = new GamePanel(this.player, this.room);
        menuPanel = new MenuPanel(this);
        showGamePanel();
    }

    /** 
     * Toggled Spiel- und MenüPanel während Spiel
     */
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

    /** 
     * zeigt Game-Panel
     */
    public void showGamePanel() {
        running = true;
        switchToPanel(gamePanel);
    }

    /** 
     * zeigt Menü-Panel
     */
    public void showMenuPanel() {
        switchToPanel(menuPanel);
        running = false;
    }

    /** 
     * zeigt Game-Over-Panel
     */
    public void showEndPanel(){
        running = false;
        switchToPanel(endPanel);
    }

    /** 
     * Wechselt zu gegebenem Panel
     * @param newPanel
     */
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

    /** 
     * Updatet Panels, Game-Over-Check und Gegnerwellen
     */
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
                room.buildEnemy(Mathematics.randomThreshold(0, GameBoundaries.softXMax), Mathematics.randomThreshold(0, GameBoundaries.softYMax));
                }
            }
            currentPanel.update();
        }
    }

    /** 
     * Sind wir im Spiel?
     * @return boolean
     */
    public boolean isGameActive() {
        return currentPanel == gamePanel;
    }

    /** 
     * Sind wir im Menü?
     * @return boolean
     */
    public boolean isMenuActive() {
        return currentPanel == menuPanel;
    }

    /** 
     * Sind wir am Ende?
     * @return boolean
     */
    public boolean isEndActive() {
        return currentPanel == endPanel;
    }

    /** 
     * Update des FPS-Counters
     * @param fps
     */
    public void updateFPS(int fps) {
        this.gamePanel.updateFPS(fps);
    }

    /** 
     * Ist das Spiel vorbei?
     * @return boolean
     */
    public boolean getGameOver(){
        return gameOver;
    }

    /** 
     * Ist das Spiel unterbrochen?
     * @return boolean
     */
    public boolean getRunning(){
        return running;
    }

    /** 
     * Wie viele Wellen wurden besiegt?
     * @return int
     */
    public int getWaves(){
        return waves;
    }

    /** 
     * Setzt bei Neustart Parameter zurück/tauscht Objekte aus und initialisiert Panels neu
     * @param player
     * @param room
     */
    public void setNew(Player player, Room room){
        this.player = player;
        this.room = room;
        waves = -1;
        gameOver = false;
        initializePanels();
    }
}
