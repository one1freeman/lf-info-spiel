/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package de.gmi.lkinfo.roguelike;

import de.gmi.lkinfo.roguelike.model.entities.Player;

public class Game implements Runnable
{
    private static volatile Game game = null;
    private GameWindow gameWindow;

    long lastFrameTime;

    Thread gameThread;
    Player player;
    
    private Game()
    {
        player = new Player(5, 5, 10, 100);
        gameWindow = new GameWindow(player);
        lastFrameTime = System.currentTimeMillis();
        startGameThread();
    }

    public static Game getInstance()
    {
        if (game == null)
        {
            game = new Game();
        }
        return game;
    }
    
    public void update()
    {
        this.gameWindow.update();
    }
    
    public void checkCollision()
    {
        System.out.println("check collision");
    }
    
    public void checkGameOver()
    {
        System.out.println("check game over");
    }
    
    public void gameOver()
    {
        
    }

    public void startGameThread() {
        gameThread = new Thread(this);
        gameThread.start();
    }

    @Override
    public void run() {
        while(gameThread != null) {
            long time = System.currentTimeMillis();
            if (time - 16 > lastFrameTime) {   // update ever 16 ms --> 60 fps
                lastFrameTime = time;
                // game loop
                // checkCollision();
                // checkGameOver();
                update();
            }
        }
    }
}
