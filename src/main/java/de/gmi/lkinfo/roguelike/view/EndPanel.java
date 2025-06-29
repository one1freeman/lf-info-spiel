package de.gmi.lkinfo.roguelike.view;

import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.event.MouseEvent;

import javax.swing.Box;
import javax.swing.BoxLayout;

import de.gmi.lkinfo.roguelike.Game;
import de.gmi.lkinfo.roguelike.GameWindow;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;

public class EndPanel extends AbstractPanel {
    private final int screenWidth;
    private final int screenHeight;

    public EndPanel(GameWindow window)
    {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        // screenWidth = gd.getDisplayMode().getWidth();
        // screenHeight = gd.getDisplayMode().getHeight();
        screenWidth = DisplaySpecs.getWidth();     // standardisierte screen größe bis window scaling implementiert
        screenHeight = DisplaySpecs.getHeight();

        int titleFontSize = Math.round((float)screenHeight / (float)7.2);
        int buttonFontSize = Math.round((float)screenHeight / (float)10);
        int buttonBorderTickness = Math.round((float)screenHeight / (float)72);
        Font titleFont = new Font(this.getFont().getName(), Font.PLAIN, titleFontSize);
        Font buttonFont = new Font(this.getFont().getName(), Font.PLAIN, buttonFontSize);
        
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        MenuLabel title = new MenuLabel(this.getFont(), "Game Over, Fettsack");
        title.setFont(titleFont);
        title.setMaximumSize(new Dimension(screenWidth, screenHeight / 4));
        this.add(title);

        MenuLabel waves = new MenuLabel(this.getFont(), "You survived " + window.getWaves() + " waves");
        waves.setFont(buttonFont);
        waves.setMaximumSize(new Dimension(screenWidth, screenHeight / 4));
        this.add(waves);
        
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
        MenuButton restartButton = new MenuButton(this.getFont(), "Restart");
        restartButton.setFont(buttonFont);
        restartButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        restartButton.setBorderThickness(buttonBorderTickness);
        restartButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Game.getInstance().setGame();
            }
        });
        this.add(restartButton);
        
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
        MenuButton exitButton = new MenuButton(this.getFont(), "Quit");
        exitButton.setVisible(true);
        exitButton.setFont(buttonFont);
        exitButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        exitButton.setBorderThickness(buttonBorderTickness);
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
