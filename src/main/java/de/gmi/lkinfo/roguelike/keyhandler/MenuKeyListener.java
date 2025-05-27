package de.gmi.lkinfo.roguelike.keyhandler;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;


public class MenuKeyListener implements KeyListener{
    public boolean escPressed;

    public MenuKeyListener(){

    }

    @Override
    public void keyTyped(KeyEvent e){
    }

    @Override
    public void keyPressed(KeyEvent e){
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_ESCAPE){
            escPressed = true;
        }
    }

    @Override
    public void keyReleased(KeyEvent e){
        int code = e.getKeyCode();

        if(code == KeyEvent.VK_ESCAPE){
            escPressed = false;
        }
    }
}
