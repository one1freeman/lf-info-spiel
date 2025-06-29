package de.gmi.lkinfo.roguelike;

import java.awt.event.ActionEvent;

import javax.swing.AbstractAction;
import javax.swing.ActionMap;
import javax.swing.ImageIcon;
import javax.swing.InputMap;
import javax.swing.JComponent;
import javax.swing.JFrame;
import javax.swing.KeyStroke;

import de.gmi.lkinfo.roguelike.model.entities.Enemy;
import de.gmi.lkinfo.roguelike.model.entities.Player;
import de.gmi.lkinfo.roguelike.model.levels.Room;
import de.gmi.lkinfo.roguelike.view.AbstractPanel;
import de.gmi.lkinfo.roguelike.view.EndPanel;
import de.gmi.lkinfo.roguelike.view.GamePanel;
import de.gmi.lkinfo.roguelike.view.MenuPanel;

public class GameWindow extends JFrame
{
    private GamePanel gamePanel;
    private MenuPanel menuPanel;
    private EndPanel endPanel;
    private AbstractPanel currentPanel;
    private final Player player;
    private Room room;
    private Enemy enemy;
    public boolean running = true;
    public boolean gameOver = false;

    public GameWindow(Player player, Room room) {
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setResizable(false);
        this.setTitle("Der zerbrochene Zeigestab");

        this.player = player;
        this.room = room;
        initializePanels();
        setupKeyBindings();
        showGamePanel();

        this.pack();
        this.setLocationRelativeTo(null);
        this.setVisible(true);
        this.setExtendedState(this.getExtendedState()/*|JFrame.MAXIMIZED_BOTH*/);

        ImageIcon img = new ImageIcon("src/main/java/de/gmi/lkinfo/roguelike/graphics/icon.png");
        setIconImage(img.getImage());
    }

    private void initializePanels() {
        gamePanel = new GamePanel(this.player, this.room);
        menuPanel = new MenuPanel();
        endPanel  = new EndPanel();
    }

    private void setupKeyBindings() {
        InputMap inputMap = getRootPane().getInputMap(JComponent.WHEN_IN_FOCUSED_WINDOW);
        ActionMap actionMap = getRootPane().getActionMap();

        inputMap.put(KeyStroke.getKeyStroke("ESCAPE"), "toggleMenu");
        actionMap.put("toggleMenu", new AbstractAction() {
                @Override
                public void actionPerformed(ActionEvent e) {
                if(!gameOver){
                    if (currentPanel == gamePanel) {
                        showMenuPanel();
                        running = false;
                    } else {
                        running = true;
                        showGamePanel();
                    }
                }
            }
        });
    }

    public void showGamePanel() {
        switchToPanel(gamePanel);
    }

    public void showMenuPanel() {
        switchToPanel(menuPanel);
    }

    public void showEndPanel(){
        switchToPanel(endPanel);
    }

    private void switchToPanel(AbstractPanel newPanel) {
        if (currentPanel != null) {
            this.remove(currentPanel);
        }

        currentPanel = newPanel;
        this.add(currentPanel);

        this.revalidate();
        this.repaint();

        currentPanel.requestFocusInWindow();

        this.pack();
    }

    public void update() {
        if (player.getHealth() <= 0){
            if (!gameOver){
                showEndPanel();
            }
            gameOver = true;
            running = false;
        }
        currentPanel.update();
    }

    public boolean isGameActive() {
        return currentPanel == gamePanel;
    }

    public boolean isMenuActive() {
        return currentPanel == menuPanel;
    }

    public boolean isEndActive() {
        return currentPanel == endPanel;
    }

    public void updateFPS(int fps) {
        this.gamePanel.updateFPS(fps);
    }
}
