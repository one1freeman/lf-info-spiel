package de.gmi.lkinfo.roguelike.view;

import java.awt.Dimension;
import java.awt.event.MouseEvent;
import java.util.AbstractMap.SimpleEntry;
import java.util.ArrayList;

import javax.swing.BoxLayout;

import de.gmi.lkinfo.roguelike.GameWindow;
import de.gmi.lkinfo.roguelike.database.Database;
import de.gmi.lkinfo.roguelike.database.DatabaseClient;
import de.gmi.lkinfo.roguelike.database.DatabaseLocal;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;

/**
 * ScoreboardPanel
 * Panel mit den höchsten Scores
 * @author Roman
 */
public class ScoreboardPanel extends AbstractPanel
{
    private final int screenWidth;
    private final int screenHeight;
    
    MenuLabel title;
    ScoreboardLabel scoreboard;
    MenuButton backButton;
    
    /**
     * Erzeugt ein neues ScoreboardPanel
     * @param window das GameWindow, im dem das Panel enthalten ist
     */
    public ScoreboardPanel(GameWindow window)
    {
        screenWidth = DisplaySpecs.getWidth();     // standardisierte screen größe bis window scaling implementiert
        screenHeight = DisplaySpecs.getHeight();

        /* Layout (Höhe/16):
        Titel               3
        Scores-MenuLabel   10
        Back-Button         2
        Abstand zum Rand    1
        */
        
        // Panel Setup
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        this.setBackground(MenuColors.BACKGROUND);
        this.setForeground(MenuColors.FOREGROUND);
        
        // Titel "Highscores"
        title = new MenuLabel("Highscores");
        title.setFont(MenuLayout.getTitleFont());
        title.setMaximumSize(new Dimension(screenWidth, screenHeight * 3 / 16));
        title.setForeground(MenuColors.FOREGROUND);
        this.add(title);
        
        ArrayList<SimpleEntry<String, Integer>> scores = new ArrayList<SimpleEntry<String, Integer>>();
        Database db = new DatabaseLocal();
        int exitCode = db.updateData();
        
        if (exitCode == 0)
        {
            for (int i = 0; i < 8 && i < db.getUsersAmount(); i++) {
                scores.add(new SimpleEntry<String, Integer>(db.getFromNames(i), db.getFromHighscores(i)));
            }
        }
        else if (exitCode == 1)
        {
            scores.add(new SimpleEntry<String, Integer>("Connection error", exitCode));
        }
        else if (exitCode == 2)
        {
            scores.add(new SimpleEntry<String, Integer>("Server error", exitCode));
        }
        else if (exitCode == 3)
        {
            scores.add(new SimpleEntry<String, Integer>("Client error", exitCode));
        }
        
        // Scoreboard
        scoreboard = new ScoreboardLabel(scores);
        scoreboard.setFont(MenuLayout.getButtonFont());
        scoreboard.setMaximumSize(new Dimension(screenWidth * 4 / 5, screenHeight * 10 / 16));
        scoreboard.setForeground(MenuColors.FOREGROUND);
        this.add(scoreboard);
        
        // Button "Back"
        backButton = new MenuButton("Back");
        backButton.setVisible(true);
        backButton.setFont(MenuLayout.getButtonFont());
        backButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        backButton.setForeground(MenuColors.BTN_FOREGROUND);
        backButton.setBackgroundNormal(MenuColors.BTNEXIT_NORMAL);
        backButton.setBackgroundHover(MenuColors.BTNEXIT_HOVER);
        backButton.setBackgroundPressed(MenuColors.BTNEXIT_PRESSED);
        backButton.setBorderThickness(MenuLayout.getButtonBorderThickness());
        backButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                window.showStartPanel();
            }
        });
        this.add(backButton);
        this.setDoubleBuffered(true);
        this.setFocusable(true);
        this.requestFocusInWindow();
    }
    @Override
    public void addNotify() {
        super.addNotify();
        this.requestFocusInWindow();
    }
    
    @Override
    public void update(){
        this.repaint();
    }
}
