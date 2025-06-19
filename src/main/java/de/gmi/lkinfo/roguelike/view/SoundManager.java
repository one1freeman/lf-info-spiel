package de.gmi.lkinfo.roguelike.view;

import java.io.IOException;
import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;
import javax.sound.sampled.UnsupportedAudioFileException;

public class SoundManager
{
    Clip clip;      //Variable für den jeweiligen Sound
    URL soundURL[] = new URL[30];       //Array der alle Sounds des Spiels verwaltet

    public SoundManager()
    {
        soundURL[0] = getClass().getResource("Sound/Kratzen.wav");     //intitialisieren der einzelnen Sounds
        soundURL[1] = getClass().getResource("Sound/Fluffing-a-Duck(chosic.com).wav");
    }

    public void setFile(int i)      //Sound aus Array laden  
    {
        try{
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
            clip = AudioSystem.getClip();
            clip.open(ais);
            System.out.println("Sound "+ i + " geladen");
        }catch(Exception e){
            System.out.println(e);
        }


    }
    
    public void play()      //Methode um Sound abzuspielen
    {
        clip.start();
    }

    public void loop()      //Methode umn spund zu Loopen
    {
        clip.loop(Clip.LOOP_CONTINUOUSLY);
    }

    public void stop()      //Metohde um Sound zu stoppen
    {
        clip.stop();
    }
    

} 