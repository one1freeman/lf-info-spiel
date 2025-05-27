package de.gmi.lkinfo.roguelike;

import java.io.*;
import javax.swing.*;

public class Frame {
    public Frame()
    {
        JFrame frame = new JFrame();
        frame.setSize(1280, 720);

        frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
        frame.setVisible(true);
    }
}
