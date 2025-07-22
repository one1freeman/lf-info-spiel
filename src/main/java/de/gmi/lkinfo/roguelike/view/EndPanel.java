package de.gmi.lkinfo.roguelike.view;

import de.gmi.lkinfo.roguelike.Game;
import de.gmi.lkinfo.roguelike.GameWindow;
import de.gmi.lkinfo.roguelike.database.Database;
import de.gmi.lkinfo.roguelike.database.DatabaseClient;
import de.gmi.lkinfo.roguelike.database.DatabaseLocal;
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
 * EndPanel
 * Panel, das am Spielende angezeigt wird
 * @author Roman, u.a. Valentin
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
    MenuButton menuButton;
    
    /**
     * Erzeugt ein neues EndPanel
     * @param window das GameWindow, in dem das Panel enthalten ist
     */
    public EndPanel(GameWindow window)
    {
        screenWidth = DisplaySpecs.getWidth();     // standardisierte screen größe bis window scaling implementiert
        screenHeight = DisplaySpecs.getHeight();

        /* Layout (Höhe/16):
        Titel               3
        Raumzähler          3
        Namenseingabe       2
        Abstandshalter      1
        Restart-Button      2
        Abstandshalter      1
        MainMenu-Button     2
        */
        
        // Panel Setup
        this.setLayout(new BoxLayout(this, BoxLayout.Y_AXIS));
        this.setPreferredSize(new Dimension(screenWidth, screenHeight));
        this.setBackground(MenuColors.BACKGROUND);
        this.setForeground(MenuColors.FOREGROUND);
        this.addFocusListener(new FocusAdapter() {
            @Override
            public void focusGained(FocusEvent e) {
                super.focusGained(e);
                highscoreTextBox.requestFocusInWindow();
            }
        });
        // Titel "Game Over"
        title = new MenuLabel("Game Over");
        title.setFont(MenuLayout.getTitleFont());
        title.setMaximumSize(new Dimension(screenWidth, screenHeight * 3 / 16));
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
        
        // Wechselnder Beschreibungstext zur Nicknameeingabe
        highscoreDesc = new MenuLabel("Please enter your nickname");
        highscoreDesc.setFont(MenuLayout.getButtonFont());
        highscoreDesc.setMaximumSize(new Dimension(screenWidth, screenHeight / 8));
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
        highscoreTextLabel.setForeground(MenuColors.FOREGROUND);
        highscoreTextLabel.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        highscoreTextLabel.setAlignRight(true);
        highscorePanel.add(highscoreTextLabel);
        // Eingabetextfeld
        highscoreTextBox = new MenuTextBox();
        highscoreTextBox.setFont(MenuLayout.getButtonFont());
        highscoreTextBox.setForeground(MenuColors.FOREGROUND);
        highscoreTextBox.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        highscoreTextBox.addKeyListener(new KeyAdapter() {
            @Override
            public void keyPressed(KeyEvent e) {
                super.keyPressed(e);                
                // Wenn Enter gedrückt und Textbox nicht leer, Highscore an Datenbank senden
                if (e.getKeyCode() == KeyEvent.VK_ENTER)
                {
                    highscoreDesc.setText("Uploading...");
                    Database dbClient = new DatabaseLocal();
                    if (highscoreTextBox.getText() != null)
                    {
                        int statusCode = dbClient.setHighscore(highscoreTextBox.getText(), window.getWave());
                        switch (statusCode)
                        {
                            case 0:
                                highscoreDesc.setText("Highscore uploaded successfully");
                                highscoreTextBox.setEnabled(false);
                                break;
                            case 1:
                                highscoreDesc.setText("Could not connect to server");
                                break;
                            case 2:
                                highscoreDesc.setText("Server error");
                                break;
                            case 3:
                                highscoreDesc.setText("Client error");
                                break;
                            case 4:
                                highscoreDesc.setText("Upload skipped. Value is lower");
                                break;
                            case 5:
                                highscoreDesc.setText("Invalid username");
                                break;
                            default:
                                highscoreDesc.setText("Undefined error. Here be dragons!");
                        }
                    }
                }
                else if (e.getKeyChar() != KeyEvent.CHAR_UNDEFINED)
                {
                    highscoreDesc.setText("When ready, press Enter to upload score");
                }
            }
        });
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
            public void mousePressed(MouseEvent e) {
                super.mousePressed(e);
                Game.getInstance().setGame();
            }
        });
        this.add(restartButton);
        
        // Abstandshalter
        this.add(Box.createRigidArea(new Dimension(0, screenHeight / 16)));
       
        // Button "Quit Game"
        menuButton = new MenuButton("Main Menu");
        menuButton.setFont(MenuLayout.getButtonFont());
        menuButton.setMaximumSize(new Dimension(screenWidth / 2, screenHeight / 8));
        menuButton.setForeground(MenuColors.BTN_FOREGROUND);
        menuButton.setBackgroundNormal(MenuColors.BTNEXIT_NORMAL);
        menuButton.setBackgroundHover(MenuColors.BTNEXIT_HOVER);
        menuButton.setBackgroundPressed(MenuColors.BTNEXIT_PRESSED);
        menuButton.setBorderThickness(MenuLayout.getButtonBorderThickness());
        menuButton.addMouseListener(new MouseAdapter() {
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
