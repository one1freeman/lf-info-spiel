package de.gmi.lkinfo.roguelike.keyhandler;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

import de.gmi.lkinfo.roguelike.model.entities.Player;


public class GameKeyListener implements KeyListener{
    public boolean upPressed, downPressed, leftPressed, rightPressed;
    private Player player;

    public GameKeyListener(Player player){
        this.player = player;
    }

    @Override
    public void keyTyped(KeyEvent e){
    }

    @Override
    public void keyPressed(KeyEvent e){
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W){
            upPressed = true;
        }
        if(code == KeyEvent.VK_A){
            leftPressed = true;
        }
        if(code == KeyEvent.VK_S){
            downPressed = true;
        }
        if(code == KeyEvent.VK_D){
            rightPressed = true;
        }

        update();
    }

    @Override
    public void keyReleased(KeyEvent e){
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_W){
            upPressed = false;
        }
        if(code == KeyEvent.VK_A){
            leftPressed = false;
        }
        if(code == KeyEvent.VK_S){
            downPressed = false;
        }
        if(code == KeyEvent.VK_D){
            rightPressed = false;
        }
    }

    private void update(){
        if(upPressed){
            player.y -= 1;
        }
        if(leftPressed){
            player.x -= 1;
        }
        if(downPressed){
            player.y += 1;
        }
        if(rightPressed){
            player.x += 1;
        }
        System.out.print("x: ");
        System.out.print(player.x);
        System.out.print(" y: ");
        System.out.println(player.y);
    }
}
