package de.gmi.lkinfo.roguelike.view;

import de.gmi.lkinfo.roguelike.Game;
import de.gmi.lkinfo.roguelike.GameWindow;
import de.gmi.lkinfo.roguelike.util.DisplaySpecs;
import java.awt.Dimension;
import java.awt.event.FocusAdapter;
import java.awt.event.FocusEvent;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JPanel;

/**
 *
 * @author Roman
 */
public class EndPanel extends AbstractPanel {
    private final int screenWidth;
    private final int screenHeight;
    
    MenuLabel title;
    MenuLabel waves;
    MenuLabel highscoreDesc;
    JPanel highscorePanel;
    MenuLabel highscoreTextLabel;
    MenuTextBox highscoreTextBox;
    MenuButton restartButton;
    MenuButton exitButton;
    
    /**
     * Erzeugt ein neues EndPanel
     * @param window das GameWindow, in dem das Panel enthalten ist
     */
    public EndPanel(GameWindow window)
    {
        screenWidth = DisplaySpecs.getWidth();     // standardisierte screen größe bis window scaling implementiert
        screenHeight = DisplaySpecs.getHeight();

        // Panel Setup
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(MenuColors.BACKGROUND);
        this.setForeground(MenuColors.FOREGROUND);
        this.addFocusListener(new FocusAdapter() {
            public void focusGained(FocusEvent e) {
                highscoreTextBox.requestFocusInWindow();
            }
        });
        // Titel "Game Over"
        title = new MenuLabel("Game Over");
        title.setFont(MenuLayout.getTitleFont());
        title.setMaximumSize(new Dimension(screenWidth, screenHeight / 4));
        title.setForeground(MenuColors.FOREGROUND);
        this.add(title);

        // Raumzähler
        String wavesText;
        if (window.getWave() == 1)
            wavesText = "You survived 1 room";
        else wavesText = "You survived " + window.getWave() + " rooms";
        waves = new MenuLabel(wavesText);
        waves.setFont(MenuLayout.getButtonFont());
        waves.setMaximumSize(new Dimension(screenWidth, screenHeight / 8));
        title.setForeground(MenuColors.FOREGROUND);
        this.add(waves);
        
        highscoreDesc = new MenuLabel("Highscore! Congratulations!");
        highscoreDesc.setFont(MenuLayout.getButtonFont());
        highscoreDesc.setMaximumSize(new Dimension(screenWidth, screenHeight / 10));
        highscoreDesc.setForeground(MenuColors.FOREGROUND);
        this.add(highscoreDesc);
        
        // Bei Highscore: Namenseingabe
        highscorePanel = new JPanel();
        highscorePanel.setLayout(new BoxLayout(highscorePanel, BoxLayout.X_AXIS));
        highscorePanel.setBackground(MenuColors.BACKGROUND);
        highscorePanel.setMaximumSize(new Dimension(screenWidth, screenHeight / 8));
        
        // Eingabebeschriftung
        highscoreTextLabel = new MenuLabel("Your Name: ");
        highscoreTextLabel.setFont(MenuLayout.getButtonFont());
        //highscoreTextLabel.setMaximumSize(new Dimension(screenWidth / 8, screenHeight / 8));
        highscoreTextLabel.setForeground(MenuColors.FOREGROUND);
        //highscoreTextLabel.adjustWidthToText(0);
        highscorePanel.add(highscoreTextLabel);
        // Eingabetextfeld
        highscoreTextBox = new MenuTextBox();
        highscoreTextBox.setFont(MenuLayout.getButtonFont());
        //highscoreTextBox.setMaximumSize(new Dimension(screenWidth / 4, screenHeight / 8));
        highscoreTextBox.setForeground(MenuColors.FOREGROUND);
        highscorePanel.add(highscoreTextBox);
        this.add(highscorePanel);
        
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
        restartButton.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                Game.getInstance().setGame();
            }
        });
        this.add(restartButton);
        
        // Abstandshalter
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
       
        // Button "Quit Game"
        exitButton = new MenuButton("Quit Game");
        exitButton.setFont(MenuLayout.getButtonFont());
        exitButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        exitButton.setForeground(MenuColors.BTN_FOREGROUND);
        exitButton.setBackgroundNormal(MenuColors.BTNEXIT_NORMAL);
        exitButton.setBackgroundHover(MenuColors.BTNEXIT_HOVER);
        exitButton.setBackgroundPressed(MenuColors.BTNEXIT_PRESSED);
        exitButton.setBorderThickness(MenuLayout.getButtonBorderThickness());
        exitButton.addMouseListener(new MouseAdapter() {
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
