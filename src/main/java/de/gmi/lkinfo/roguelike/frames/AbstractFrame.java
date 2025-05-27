package de.gmi.lkinfo.roguelike.frames;

import javax.swing.*;

public abstract class AbstractFrame {
    private JFrame frame;

    public AbstractFrame() {
        frame = new JFrame();
        frame.setSize(1280, 720);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setVisible(false);
    }

    public void hide() {
        frame.setVisible(false);
    }

    public void show() {
        frame.setVisible(true);
    }
    public abstract void update();
}
