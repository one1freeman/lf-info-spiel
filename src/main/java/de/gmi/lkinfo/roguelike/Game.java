/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

package de.gmi.lkinfo.roguelike;

import de.gmi.lkinfo.roguelike.FrameManager;

public class Game
{
    private static volatile Game game = null;
    private FrameManager frameManager;
    
    private Game()
    {
        frameManager = new FrameManager();
        frameManager.renderCurrentFrame();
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
        
    }
    
    public void checkCollision()
    {
        
    }
    
    public void gameLoop()
    {
        
    }
    
    public void checkGameOver()
    {
        
    }
    
    public void gameOver()
    {
        
    }
}
