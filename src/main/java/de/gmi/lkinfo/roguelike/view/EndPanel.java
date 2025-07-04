package de.gmi.lkinfo.roguelike.view;

import de.gmi.lkinfo.roguelike.Game;
import de.gmi.lkinfo.roguelike.GameWindow;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.event.MouseEvent;
import javax.swing.Box;
import javax.swing.BoxLayout;

/**
 *
 * @author Roman
 */
public class EndPanel extends AbstractPanel {
    private final int screenWidth;
    private final int screenHeight;

    /**
     * Erzeugt ein neues EndPanel
     * @param window das GameWindow, in dem das Panel enthalten ist
     */
    public EndPanel(GameWindow window)
    {
        screenWidth = DisplaySpecs.getWidth();     // standardisierte screen größe bis window scaling implementiert
        screenHeight = DisplaySpecs.getHeight();

        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        
        this.setBackground(MenuColors.BACKGROUND);
        this.setForeground(MenuColors.FOREGROUND);
        
        MenuLabel title = new MenuLabel(MenuLayout.getButtonFont(), "Game Over");
        title.setFont(MenuLayout.getTitleFont());
        title.setMaximumSize(new Dimension(screenWidth, screenHeight / 4));
        title.setForeground(MenuColors.FOREGROUND);
        this.add(title);

        String wavesText;
        if (window.getWaves() == 1) 
            wavesText = "You survived 1 room";
        else wavesText = "You survived " + window.getWaves() + " rooms";
        MenuLabel waves = new MenuLabel(MenuLayout.getButtonFont(), wavesText);
        waves.setFont(MenuLayout.getButtonFont());
        waves.setMaximumSize(new Dimension(screenWidth, screenHeight / 8));
        title.setForeground(MenuColors.FOREGROUND);
        this.add(waves);
        
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
        MenuButton restartButton = new MenuButton(MenuLayout.getButtonFont(), "Restart");
        restartButton.setFont(MenuLayout.getButtonFont());
        restartButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        restartButton.setForeground(MenuColors.BTN_FOREGROUND);
        restartButton.setBackgroundNormal(MenuColors.BTN_NORMAL);
        restartButton.setBackgroundHover(MenuColors.BTN_HOVER);
        restartButton.setBackgroundPressed(MenuColors.BTN_PRESSED);
        restartButton.setBorderThickness(MenuLayout.getButtonBorderThickness());
        restartButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Game.getInstance().setGame();
            }
        });
        this.add(restartButton);
        
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
        MenuButton exitButton = new MenuButton(MenuLayout.getButtonFont(), "Quit Game");
        exitButton.setFont(MenuLayout.getButtonFont());
        exitButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        exitButton.setForeground(MenuColors.BTN_FOREGROUND);
        exitButton.setBackgroundNormal(MenuColors.BTNEXIT_NORMAL);
        exitButton.setBackgroundHover(MenuColors.BTNEXIT_HOVER);
        exitButton.setBackgroundPressed(MenuColors.BTNEXIT_PRESSED);
        exitButton.setBorderThickness(MenuLayout.getButtonBorderThickness());
        exitButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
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
    
    public void update(){
        this.repaint();
    }
}
