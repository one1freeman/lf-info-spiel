package de.gmi.lkinfo.roguelike.view;

import de.gmi.lkinfo.roguelike.Game;
import de.gmi.lkinfo.roguelike.GameWindow;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;
import java.awt.Dimension;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.MouseEvent;
import javax.swing.Box;
import javax.swing.BoxLayout;

/**
 * MenuPanel
 * ist im Prinzip ein Pausemenü
 * @author v.a. Roman
 */
public class MenuPanel extends AbstractPanel {
    private final int screenWidth;
    private final int screenHeight;

    MenuLabel title;
    MenuButton backButton;
    MenuButton restartButton;
    MenuButton menuButton;
    
    /**
     * Erzeugt ein neues MenuPanel
     * @param window das GameWindow, in dem das Panel enthalten ist
     */
    public MenuPanel(GameWindow window)
    {
        screenWidth = DisplaySpecs.getWidth();     // standardisierte screen größe bis window scaling implementiert
        screenHeight = DisplaySpecs.getHeight();

        /* Layout (Höhe/16)
        Titel               3
        Abstandshalter      1
        Back-Button         2
        Abstandshalter      1
        Restart-Button      2
        Abstandshalter      1
        Menu-Button         2
        */
        
        // Panel Setup
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setBackground(MenuColors.BACKGROUND);
        this.setForeground(MenuColors.FOREGROUND);
        this.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                backButton.requestFocusInWindow();
            }
        });
        
        // Titel "Game Paused"
        title = new MenuLabel("Game Paused");
        title.setFont(MenuLayout.getTitleFont());
        title.setMaximumSize(new Dimension(screenWidth, screenHeight * 3 / 16));
        title.setForeground(MenuColors.FOREGROUND);
        this.add(title);
        
        // Abstandshalter
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 4)));
        
        // Button "Back to Game"
        backButton = new MenuButton("Back to Game");
        backButton.setFont(MenuLayout.getButtonFont());
        backButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        backButton.setForeground(MenuColors.BTN_FOREGROUND);
        backButton.setBackgroundNormal(MenuColors.BTN_NORMAL);
        backButton.setBackgroundHover(MenuColors.BTN_HOVER);
        backButton.setBackgroundPressed(MenuColors.BTN_PRESSED);
        backButton.setBorderThickness(MenuLayout.getButtonBorderThickness());
        backButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                window.showGamePanel();
            }
        });
        this.add(backButton);
        
        // Abstandshalter
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
        // Button "Restart"
        restartButton = new MenuButton("Restart");
        restartButton.setFont(MenuLayout.getButtonFont());
        restartButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        restartButton.setForeground(MenuColors.BTN_FOREGROUND);
        restartButton.setBackgroundNormal(MenuColors.BTN_NORMAL);
        restartButton.setBackgroundHover(MenuColors.BTN_HOVER);
        restartButton.setBackgroundPressed(MenuColors.BTN_PRESSED);
        restartButton.setBorderThickness(MenuLayout.getButtonBorderThickness());
        restartButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                Game.getInstance().setGame();
            }
        });
        this.add(restartButton);
        
        // Abstandshalter
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
        // Button "Main Menu"
        menuButton = new MenuButton("Main Menu");
        menuButton.setFont(MenuLayout.getButtonFont());
        menuButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        menuButton.setForeground(MenuColors.BTN_FOREGROUND);
        menuButton.setBackgroundNormal(MenuColors.BTNEXIT_NORMAL);
        menuButton.setBackgroundHover(MenuColors.BTNEXIT_HOVER);
        menuButton.setBackgroundPressed(MenuColors.BTNEXIT_PRESSED);
        menuButton.setBorderThickness(MenuLayout.getButtonBorderThickness());
        menuButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                window.showStartPanel();
            }
        });
        this.add(menuButton);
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
