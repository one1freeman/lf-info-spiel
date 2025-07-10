package de.gmi.lkinfo.roguelike.view;

import de.gmi.lkinfo.roguelike.Game;
import de.gmi.lkinfo.roguelike.GameWindow;
import de.gmi.lkinfo.roguelike.database.DatabaseClient;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;
import java.awt.Dimension;
import java.awt.event.MouseEvent;
import javax.swing.Box;
import javax.swing.BoxLayout;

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
    MenuLabel scoreboard;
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
        Titel                3
        Scores-MenuLabel    11
        Back-Button          2
        */
        
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        this.setBackground(MenuColors.BACKGROUND);
        this.setForeground(MenuColors.FOREGROUND);
        
        title = new MenuLabel("Highscores");
        title.setFont(MenuLayout.getTitleFont());
        title.setMaximumSize(new Dimension(screenWidth, screenHeight * 3 / 16));
        title.setForeground(MenuColors.FOREGROUND);
        this.add(title);
        
        String scores = "";
        DatabaseClient db = new DatabaseClient();
        int exitCode = db.updateData();

        if (exitCode == 0)
        {
            for (int i = 0; i < db.getUsersAmount(); i++) {
            scores += System.lineSeparator() + db.getFromNames(i) + " - " + db.getFromHighscores(i);
            }
        }
        else if (exitCode == 1)
        {
            scores = "Connection error";
        }
        else if (exitCode == 2)
        {
            scores = "Server error";
        }
        else if (exitCode == 3)
        {
            scores = "Client error";
        }
        
        scoreboard = new MenuLabel(scores);
        scoreboard.setFont(MenuLayout.getButtonFont());
        scoreboard.setMaximumSize(new Dimension(screenWidth, screenHeight * 11 / 16));
        scoreboard.setForeground(MenuColors.FOREGROUND);
        this.add(scoreboard);
        
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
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
    
    public void update(){
        this.repaint();
    }
}
