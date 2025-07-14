package de.gmi.lkinfo.roguelike.view;

import java.net.URL;
import java.util.ArrayList;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;

import javax.sound.sampled.AudioInputStream;
import javax.sound.sampled.AudioSystem;
import javax.sound.sampled.Clip;

public class SoundManager
{
    private static volatile SoundManager sound = null;
    Clip clip;      //Variable für den jeweiligen Sound
    ArrayList<URL> soundURL = new ArrayList<>();    //Arraylist zum veralten der Sounds
    private final BlockingQueue<Integer> soundQueue = new LinkedBlockingQueue<>();      //Deklarieren einer Warteschlange zum verwalten der Soundeffekte
    private final Thread soundThread;       //Deklarieren eines eigenen Threads für soundeffekte 
    private boolean musicStarted = false;      

    private SoundManager()
    {
        soundURL.add(getClass().getResource("/Kratzen.wav"));     //intitialisieren der einzelnen Sounds in der Array List
        soundURL.add(getClass().getResource("/Fluffing-a-Duck(chosic.com).wav"));
        soundURL.add(getClass().getResource("/plug.wav"));
        soundURL.add(getClass().getResource("/Spucken.wav"));

        soundThread = new Thread(() -> {        //eigener Thread für Soundeffekte der dauerhaft Loopt und sounds aus soundqueue abspielt
            while (true) {
                try {
                    int soundIndex = soundQueue.take();
                    prePlaySoundeffect(soundIndex);
                } catch (Exception e) {
                    break;
                } 
                
            }
        });
        soundThread.start();
    }

    /** 
     * Spielt Musik konstant ab
     * @param i
     */
    private void prePlayMusic(int i)        //Methode um Musik abzuspielen
    {
        try{
            setFile(i);
            clip.start();
            clip.loop(Clip.LOOP_CONTINUOUSLY);
        } catch(Exception e){
            System.out.println(e);
        }
    }
    
    /** 
     * Musik in extra Thread verlagern
     * @param i
     */
    public void playMusic(int i)        //abspielen von Musik in einem eigenen Thread
    {
        if(musicStarted == true) {      //sicherstellen das Musik nicht überlagert
            return;
        }        
        musicStarted = true;        
        new Thread(() -> prePlayMusic(i)).start();
    }

    /** 
     * Spielt Sound-Effekt einmal ab
     * @param i
     */
    private void prePlaySoundeffect(int i)      //Methode um einen Soundeffekt abzuspielen
    {
        try{
            setFile(i);
            clip.start();
        } catch(Exception e){
            System.out.println(e);
        }
    }
    /** 
     * Sound in extra Thread verlagern
     * @param i
     */
    public void playSoundeffect(int i)        //abspielen eines Soundeffekts in einem eigenen Thread
    {
        soundQueue.offer(i);
    }

    /** 
     * Stoppt Musik
     */
    public void stopMusic()         // Methode um Musik wieder zu beenden
    {
        clip.stop();
    }

    /** 
     * Singleton
     * @return SoundManager
     */
    public static SoundManager getInstance(){
        if (sound == null){
            sound = new SoundManager();
        }
        return sound;
    }


    /** 
     * Setzt fest, welche Datei abgespielt werden soll
     * @param i
     */
    private void setFile(int i)      //Sound aus ArrayList laden  
    {
        try{
            AudioInputStream ais = AudioSystem.getAudioInputStream(soundURL.get(i));
            clip = AudioSystem.getClip();
            clip.open(ais);
        } catch(Exception e){
            System.out.println(e);
        }
    }
} 