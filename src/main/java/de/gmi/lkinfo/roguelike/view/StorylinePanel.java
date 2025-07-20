
package de.gmi.lkinfo.roguelike.view;

import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import java.io.File;

import javax.imageio.ImageIO;

import de.gmi.lkinfo.roguelike.GameWindow;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;

public class StorylinePanel extends AbstractPanel {
    private BufferedImage storylineImage;
    private final int screenWidth;
    private final int screenHeight;
    private boolean showStoryline = true;
    private GameWindow window;

    public StorylinePanel(GameWindow window) {
        this.window = window;
        screenWidth = DisplaySpecs.getWidth();
        screenHeight = DisplaySpecs.getHeight();
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(MenuColors.BACKGROUND);
        try {
            storylineImage = ImageIO.read(new File("src/main/java/de/gmi/lkinfo/roguelike/graphics/start.png"));
        } catch (Exception e) {
            storylineImage = null;
        }
        this.setFocusable(true);
        this.requestFocusInWindow();
        this.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e);
                if (showStoryline) {
                    showStoryline = false;
                    window.showTutorialPanel();
                }
            }
        });
    }
    @Override
    protected void paintComponent(java.awt.Graphics g) {
        super.paintComponent(g);
        if (showStoryline && storylineImage != null) {
            g.drawImage(storylineImage, 0, 0, getWidth(), getHeight(), null);
            g.setColor(java.awt.Color.BLACK);
            g.setFont(MenuLayout.getButtonFont());
            g.drawString("Press any key to continue", getWidth()/2 - 600, getHeight() - 35);

            g.setFont(MenuLayout.getStoryFont());
            g.setColor(java.awt.Color.WHITE);
            g.drawString("In a future world...", getWidth()/20, (int)Math.round(getHeight()/1.955));

            g.drawString("Stands a secret lab...", (int)Math.round(getWidth()/3.6), (int)Math.round(getHeight()/2.1));

            g.drawString("Forging a weapon...", (int)Math.round(getWidth()/1.8), (int)Math.round(getHeight()/2.15));

            g.drawString("We must survive...", (int)Math.round(getWidth()/20), (int)Math.round(getHeight()/1.11));

            g.drawString("Fight..", (int)Math.round(getWidth()/3.1), (int)Math.round(getHeight()/1.146));

            g.drawString("And find...", (int)Math.round(getWidth()/1.85), (int)Math.round(getHeight()/1.134));

            g.drawString("Our way out!", (int)Math.round(getWidth()/1.23), (int)Math.round(getHeight()/1.1));
        }
    }

    @Override
    public void update() {
        this.repaint();
    }
}
