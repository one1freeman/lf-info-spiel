package de.gmi.lkinfo.roguelike.view;

import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GraphicsDevice;
import java.awt.GraphicsEnvironment;
import java.awt.event.MouseEvent;

import javax.swing.Box;
import javax.swing.BoxLayout;

import de.gmi.lkinfo.roguelike.Game;
import de.gmi.lkinfo.roguelike.util.Displayspecs;

public class MenuPanel extends AbstractPanel {
    private final int screenWidth;
    private final int screenHeight;

    public MenuPanel()
    {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        // screenWidth = gd.getDisplayMode().getWidth();
        // screenHeight = gd.getDisplayMode().getHeight();
        screenWidth = Displayspecs.getWidth();     // standardisierte screen größe bis window scaling implementiert
        screenHeight = Displayspecs.getHeight();

        int titleFontSize = Math.round((float)screenHeight / (float)7.2);
        int buttonFontSize = Math.round((float)screenHeight / (float)10);
        int buttonBorderTickness = Math.round((float)screenHeight / (float)72);
        Font titleFont = new Font(this.getFont().getName(), Font.PLAIN, titleFontSize);
        Font buttonFont = new Font(this.getFont().getName(), Font.PLAIN, buttonFontSize);
        
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        MenuLabel title = new MenuLabel(this.getFont(), "Menü");
        title.setFont(titleFont);
        title.setMaximumSize(new Dimension(screenWidth, screenHeight / 4));
        this.add(title);
        
        MenuButton backButton = new MenuButton(this.getFont(), "Zurück");
        backButton.setFont(buttonFont);
        backButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        backButton.setBackgroundNormal(Color.ORANGE);
        backButton.setBackgroundHover(Color.GREEN);
        backButton.setBackgroundPressed(Color.BLUE);
        backButton.setForeground(Color.BLACK);
        backButton.setBorderThickness(buttonBorderTickness);
        backButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                
            }
        });
        this.add(backButton);
        
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
        MenuButton restartButton = new MenuButton(this.getFont(), "Neustart");
        restartButton.setFont(buttonFont);
        restartButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        restartButton.setBorderThickness(buttonBorderTickness);
        restartButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Game.getInstance();
            }
        });
        this.add(restartButton);
        
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
        MenuButton exitButton = new MenuButton(this.getFont(), "Beenden");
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
