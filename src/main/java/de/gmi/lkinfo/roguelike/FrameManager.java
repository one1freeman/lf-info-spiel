package de.gmi.lkinfo.roguelike;

import de.gmi.lkinfo.roguelike.frames.*;

public class FrameManager {
    private AbstractFrame currentFrame;
    private GameFrame gameFrame;
    private SettingsFrame settingsFrame;

    public FrameManager()
    {
        gameFrame = new GameFrame();
        settingsFrame = new SettingsFrame();
        currentFrame = gameFrame;
    }

    public void renderCurrentFrame(){
        currentFrame.show();
    }
}
