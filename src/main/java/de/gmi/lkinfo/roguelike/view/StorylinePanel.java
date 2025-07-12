
package de.gmi.lkinfo.roguelike.view;

import de.gmi.lkinfo.roguelike.GameWindow;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;
import java.awt.Dimension;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.image.BufferedImage;
import javax.imageio.ImageIO;
import java.io.File;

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
                if (showStoryline) {
                    showStoryline = false;
                    window.showStartPanel();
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
        }
    }

    @Override
    public void update() {
        this.repaint();
    }
}
