package de.gmi.lkinfo.roguelike.view;

import de.gmi.lkinfo.roguelike.Game;
import de.gmi.lkinfo.roguelike.GameWindow;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;
import java.awt.Dimension;
import java.awt.event.MouseEvent;
import javax.swing.Box;
import javax.swing.BoxLayout;

/**
 * StartPanel
 * wird beim Programmstart angezeigt
 * @author Roman
 */
public class StartPanel extends AbstractPanel
{
    private final int screenWidth;
    private final int screenHeight;
    
    MenuLabel title;
    MenuLabel bullshitBingoDescription;
    MenuButton startButton;
    MenuButton scoreboardButton;
    MenuButton exitButton;
    
    /**
     * Erzeugt ein neues StartPanel
     * @param window das GameWindow, im dem das Panel enthalten ist
     */
    public StartPanel(GameWindow window)
    {
        screenWidth = DisplaySpecs.getWidth();     // standardisierte screen größe bis window scaling implementiert
        screenHeight = DisplaySpecs.getHeight();

        /* Layout (Höhe/16)
        Titel               3
        Bullshitbingotext   3
        Abstandshalter      1
        Start-Button        2
        Abstandshalter      1
        Highscore-Button    2
        Abstandshalter      1
        Quit Game-Button    2
        Abstand Rand        1
        */
        
        // Panel Setup
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBackground(MenuColors.BACKGROUND);
        this.setForeground(MenuColors.FOREGROUND);
        
        // Titel
        title = new MenuLabel("Der zerbrochene Zeigestab");
        title.setFont(MenuLayout.getTitleFont());
        title.setMaximumSize(new Dimension(screenWidth, screenHeight * 3 / 16));
        title.setForeground(MenuColors.FOREGROUND);
        this.add(title);
        
        // Bullshitbingo-Text
        bullshitBingoDescription = new MenuLabel("The most epic game of all time" + System.lineSeparator() + "implementing next-gen AI supercharging");
        bullshitBingoDescription.setFont(MenuLayout.getButtonFont());
        bullshitBingoDescription.setMaximumSize(new Dimension(screenWidth, screenHeight * 3 / 16));
        bullshitBingoDescription.setForeground(MenuColors.FOREGROUND);
        this.add(bullshitBingoDescription);
        
        // Abstandshalter
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
        // Button "Start"
        startButton = new MenuButton("Start Game");
        startButton.setFont(MenuLayout.getButtonFont());
        startButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        startButton.setForeground(MenuColors.BTN_FOREGROUND);
        startButton.setBackgroundNormal(MenuColors.BTN_NORMAL);
        startButton.setBackgroundHover(MenuColors.BTN_HOVER);
        startButton.setBackgroundPressed(MenuColors.BTN_PRESSED);
        startButton.setBorderThickness(MenuLayout.getButtonBorderThickness());
        startButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                Game.getInstance().setGame();
            }
        });
        this.add(startButton);
        
        // Abstandshalter
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
        // Button "Highscores"
        scoreboardButton = new MenuButton("Highscores");
        scoreboardButton.setFont(MenuLayout.getButtonFont());
        scoreboardButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        scoreboardButton.setForeground(MenuColors.BTN_FOREGROUND);
        scoreboardButton.setBackgroundNormal(MenuColors.BTN_NORMAL);
        scoreboardButton.setBackgroundHover(MenuColors.BTN_HOVER);
        scoreboardButton.setBackgroundPressed(MenuColors.BTN_PRESSED);
        scoreboardButton.setBorderThickness(MenuLayout.getButtonBorderThickness());
        scoreboardButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                window.showScoreboardPanel();
            }
        });
        this.add(scoreboardButton);
        
        // Abstandshalter
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
        // Button "Quit Game"
        exitButton = new MenuButton("Quit Game");
        exitButton.setVisible(true);
        exitButton.setFont(MenuLayout.getButtonFont());
        exitButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        exitButton.setForeground(MenuColors.BTN_FOREGROUND);
        exitButton.setBackgroundNormal(MenuColors.BTNEXIT_NORMAL);
        exitButton.setBackgroundHover(MenuColors.BTNEXIT_HOVER);
        exitButton.setBackgroundPressed(MenuColors.BTNEXIT_PRESSED);
        exitButton.setBorderThickness(MenuLayout.getButtonBorderThickness());
        exitButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                System.exit(0);
            }
        });
        this.add(exitButton);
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
