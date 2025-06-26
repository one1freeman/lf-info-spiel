package de.gmi.lkinfo.roguelike.view;

import java.net.URL;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class SoundManager
{
    Clip clip;      //Variable für den jeweiligen Sound
    URL soundURL[] = new URL[30];       //Array der alle Sounds des Spiels verwaltet

    public SoundManager()
    {
        soundURL[0] = getClass().getResource("Sound/Kratzen.wav");     //intitialisieren der einzelnen Sounds
        soundURL[1] = getClass().getResource("Sound/Fluffing-a-Duck(chosic.com).wav");
        soundURL[29] = getClass().getResource("Sound/plug.wav");
    }

    public void playMusic(int i)        //Methode um Musik abzuspielen
    {
        try{
            setFile(i);
            clip.start();
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch(Exception e){
            System.out.println(e);
        }
    }

    public void playSoundEffect(int i)      //Methode um einen Soundeffekt abzuspielen
    {
        try{
            setFile(i);
            clip.start();
        } catch(Exception e){
            System.out.println(e);
        }
    }

    public void stopMusic()         // Methode um Musik wieder zu beenden
    {
        clip.stop();
    }

    private void setFile(int i)      //Sound aus Array laden  
    {
        try{
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL[i]);
            clip = AudioSystem.getClip();
            clip.open(ais);
            // System.out.println("Sound "+ i + " geladen");
        } catch(Exception e){
            System.out.println(e);
        }
    }
} 