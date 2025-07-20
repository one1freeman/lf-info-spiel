package de.gmi.lkinfo.roguelike.view;

import java.awt.Font;
import java.awt.FontFormatException;
import java.awt.GraphicsEnvironment;
import java.io.IOException;

/**
 * CustomFont
 * Laderoutine für benutzerdefinierte Schriftarten
 * @author Roman
 */
public class CustomFont
{
    private static volatile CustomFont customFont = null;
    private void CustomFont()
    {
        
    }

    /** 
     * Singleton
     * @return CustomFont
     */
    public static CustomFont getInstance(){
        if (customFont == null){
            customFont = new CustomFont();
        }
        return customFont;
    }
    
    /**
     * Schriftart von Datei laden und registrieren
     * @param path Den Pfad zur Schriftartendatei
     * @param fontStyle den gewünschten Schriftstil
     * @param fontSize die gewünschte Schriftgröße
     * @return die Schriftart als Font oder null, wenn sie nicht abgerufen werden kann
     */
    public Font registerAndGetFontFromFile(String path, int fontStyle, int fontSize)
    {
        try {
            GraphicsEnvironment ge = 
                GraphicsEnvironment.getLocalGraphicsEnvironment();
            System.out.println("Schrift wird geladen: " + getClass().getResource(path));
            Font font = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream(path));
            ge.registerFont(font);
        }
        catch (IOException|FontFormatException e) {
            System.out.println("Fehler beim Auslesen einer Schriftartendatei (Phase 1):");
            e.printStackTrace();
        }
        
        try {
            Font font = Font.createFont(Font.TRUETYPE_FONT, getClass().getResourceAsStream(path));
            font = new Font(font.getName(), fontStyle , fontSize);
            return font;
        }
        catch (FontFormatException | IOException e) {
            System.out.println("Fehler beim Auslesen einer Schriftartendatei (Phase 2):");
            e.printStackTrace();
            return null;
        }
    }
}
