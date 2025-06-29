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
import de.gmi.lkinfo.roguelike.GameWindow;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;
public class MenuPanel extends AbstractPanel {
    private final int screenWidth;
    private final int screenHeight;

    public MenuPanel(GameWindow window)
    {
        GraphicsEnvironment ge = GraphicsEnvironment.getLocalGraphicsEnvironment();
        GraphicsDevice gd = ge.getDefaultScreenDevice();
        // screenWidth = gd.getDisplayMode().getWidth();
        // screenHeight = gd.getDisplayMode().getHeight();
        screenWidth = DisplaySpecs.getWidth();     // standardisierte screen größe bis window scaling implementiert
        screenHeight = DisplaySpecs.getHeight();

        final Color backgrColor = new Color(0xDED6DE);
        final Color foregrColor = new Color(0x392C31);
        final Color btnNormalColor = new Color(0x697269);
        final Color btnHoverColor = new Color(0x83918B);
        final Color btnPressedColor = new Color(0x5A555A);
        final Color btnForegrColor = new Color(0x392C31);
        final Color btnExitNormalColor = new Color(0x6C4C44);
        final Color btnExitHoverColor = new Color(0x806058);
        final Color btnExitPressedColor = new Color(0x583C48);
        
        this.setBackground(backgrColor);
        this.setForeground(foregrColor);
        // SCHRIFTART: Für das Screenshot hab ich Perfect DOS VGA 437 Win benutzt
        // wir müssen halt noch was ordentliches aussuchen und dann auch mit dem Programm mitliefern
        this.setFont(new Font(this.getFont().getName(), Font.PLAIN, this.getFont().getSize()));
        
        int titleFontSize = Math.round((float)screenHeight / (float)7.2);
        int buttonFontSize = Math.round((float)screenHeight / (float)10);
        int buttonBorderTickness = Math.round((float)screenHeight / (float)72);
        Font titleFont = new Font(this.getFont().getName(), Font.PLAIN, titleFontSize);
        Font buttonFont = new Font(this.getFont().getName(), Font.PLAIN, buttonFontSize);
        
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        MenuLabel title = new MenuLabel(this.getFont(), "Menu");
        title.setFont(titleFont);
        title.setMaximumSize(new Dimension(screenWidth, screenHeight / 4));
        title.setForeground(this.getForeground());
        this.add(title);
        
        MenuButton backButton = new MenuButton(this.getFont(), "Back to game");
        backButton.setFont(buttonFont);
        backButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        backButton.setForeground(btnForegrColor);
        backButton.setBackgroundNormal(btnNormalColor);
        backButton.setBackgroundHover(btnHoverColor);
        backButton.setBackgroundPressed(btnPressedColor);
        backButton.setBorderThickness(buttonBorderTickness);
        backButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
                window.showGamePanel();
            }
        });
        this.add(backButton);
        
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
        
        MenuButton restartButton = new MenuButton(this.getFont(), "Restart");
        restartButton.setFont(buttonFont);
        restartButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        restartButton.setForeground(btnForegrColor);
        restartButton.setBackgroundNormal(btnNormalColor);
        restartButton.setBackgroundHover(btnHoverColor);
        restartButton.setBackgroundPressed(btnPressedColor);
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
        exitButton.setForeground(btnForegrColor);
        exitButton.setBackgroundNormal(btnExitNormalColor);
        exitButton.setBackgroundHover(btnExitHoverColor);
        exitButton.setBackgroundPressed(btnExitPressedColor);
        exitButton.setBorderThickness(buttonBorderTickness);
        exitButton.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mousePressed(MouseEvent e) {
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
