package de.gmi.lkinfo.roguelike;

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
import de.gmi.lkinfo.roguelike.view.ScoreboardPanel;
import de.gmi.lkinfo.roguelike.view.StartPanel;
import de.gmi.lkinfo.roguelike.view.StorylinePanel;
import de.gmi.lkinfo.roguelike.view.TutorialPanel;

public class GameWindow extends JFrame
{
    private StartPanel startPanel;
    private ScoreboardPanel scoreboardPanel;
    private GamePanel gamePanel;
    private MenuPanel menuPanel;
    private EndPanel endPanel;
    private StorylinePanel storylinePanel;
    private AbstractPanel currentPanel;
    private TutorialPanel tutorialPanel;
    private Player player = null;
    private Room room = null;
    private boolean running = true;
    private boolean gameOver = false;
    private int wave = 0;
    private boolean transit = false;

    public GameWindow() {
        DisplaySpecs.setResolution();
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
        startPanel = new StartPanel(this);        
        gamePanel = new GamePanel(this.player, this.room);
        menuPanel = new MenuPanel(this);
        storylinePanel = new StorylinePanel(this);
        tutorialPanel = new TutorialPanel(this);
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
     * zeigt Start-Panel
     */
    public void showStartPanel() {
        running = false;
        switchToPanel(startPanel);
    }
    
    /** 
     * zeigt Scoreboard-Panel
     */
    public void showScoreboardPanel() {
        running = false;
        scoreboardPanel = new ScoreboardPanel(this);
        switchToPanel(scoreboardPanel);
    }


    public void showTutorialPanel() {
    running = false;
    switchToPanel(tutorialPanel);
    }

    public void showStorylinePanel() {
        running = false;
        switchToPanel(storylinePanel);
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

    private void createNewWave() {
        int[][] enemyPos = new int[wave + 1][2];
        int minDistanceSquared = 150 * 150; //to avoid sqrt

        for (int i = 0; i <= wave; i++){
            int x, y;
            boolean validPosition = false;

            do {
                // mindestens 250 abstand zwischen player/tür und gegnern
                x = Mathematics.randomThreshold(250, GameBoundaries.softXMax);
                y = Mathematics.randomThreshold(GameBoundaries.softYMin, GameBoundaries.softYMax);

                validPosition = true;

                for (int j = 0; j < i; j++) {
                    int dx = x - enemyPos[j][0];
                    int dy = y - enemyPos[j][1];
                    int distanceSquared = dx * dx + dy * dy;

                    if (distanceSquared < minDistanceSquared) {
                        validPosition = false;
                        break;
                    }
                }
            } while (!validPosition);

            enemyPos[i][0] = x;
            enemyPos[i][1] = y;
            room.buildEnemy(x, y);
        }
    }

    /** 
     * Updatet Panels, Game-Over-Check und Transit/Gegnerwellen
     */
    public void update() {
        if (!gameOver){
            checkGameOver();
        }
        if(!transit){
            if (room.getEnemyCount() == 0){
                // Setzt transition zu nächstem Raum
                transit(true);
            }
        } else {
            //Beendet transitionstate, sobald spieler an Tür steht -> nächste Welle geht in nächstem Raum los
            if(Mathematics.isInBounds(player.getX(), GameBoundaries.doorXMin, GameBoundaries.width) && Mathematics.isInBounds(player.getY(), GameBoundaries.doorYMin, GameBoundaries.doorYMax)){
                transit(false);
                room.clearProjectiles();
                room.clearItems();
                wave++;
                createNewWave();
            }
        }
        //update
        updateAll();
    }
          

    /** 
     * Überprüft, ob Spiel vorbei und setzt wenn ja den Endscreen
     */
    public void checkGameOver(){
        if (player.getHealth() <= 0){
            endPanel = new EndPanel(this);
            gameOver = true;
            showEndPanel();
        }
    }

    /** 
     * Updatet das Panel sowie alle Entitäten
     */
    public void updateAll(){
        if(running){
            room.updateEntities();
        }
        currentPanel.update();
    }

    /** 
     * Setzt TransitBild und setzt spieler im nächsten Raum an die Eingangstür, sobald Transit wieder vorbei
     * @param transition
     */
    public void transit(boolean transition){
        transit = transition;
        gamePanel.setTransit(transition);
        if(!transition){
            player.setX(GameBoundaries.softXMin);
            player.setY(GameBoundaries.height/2);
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
    public int getWave(){
        return wave;
    }

    /** 
     * Setzt bei Neustart Parameter zurück/tauscht Objekte aus und initialisiert Panels neu
     * @param player
     * @param room
     */
    public void setNew(Player player, Room room){
        this.player = player;
        this.room = room;
        wave = 0;
        gameOver = false;
        room.buildEnemy(Mathematics.randomThreshold(0, GameBoundaries.softXMax), Mathematics.randomThreshold(0, GameBoundaries.softYMax));
        initializePanels();
    }
}
