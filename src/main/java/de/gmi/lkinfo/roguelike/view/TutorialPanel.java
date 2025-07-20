
package de.gmi.lkinfo.roguelike.view;

import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

import de.gmi.lkinfo.roguelike.GameWindow;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;

public class TutorialPanel extends AbstractPanel {
    private BufferedImage tutorialImg;
    private final int screenWidth;
    private final int screenHeight;
    private GameWindow window;

    public TutorialPanel(GameWindow window) {
        this.window = window;
        screenWidth = DisplaySpecs.getWidth();
        screenHeight = DisplaySpecs.getHeight();
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(MenuColors.BACKGROUND);
        try {
            tutorialImg = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/tutorial.png"));
        } catch (Exception e) {
            tutorialImg = null;
        }
        this.setFocusable(true);
        this.requestFocusInWindow();
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e);
                    window.showStartPanel();
            }
        });
    }
    
    @Override
    protected void paintComponent(java.awt.Graphics g) {
        super.paintComponent(g);
            g.drawImage(tutorialImg, 0, 0, getWidth(), getHeight(), null);
    }
    
    @Override
    public void update() {
        this.repaint();
    }
}
