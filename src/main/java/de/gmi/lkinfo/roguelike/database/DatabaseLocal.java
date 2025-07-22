package de.gmi.lkinfo.roguelike.database;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.util.ArrayList;
import java.util.Scanner;

/**
 * @author Gerry
 */
public class DatabaseLocal extends Database{

    private ArrayList<String> allUsernames;
    private ArrayList<Integer> allHighscores;

    private static String FILEPATH = "highscores.txt";

    public DatabaseLocal() {
        this.allUsernames = new ArrayList<String>();
        this.allHighscores = new ArrayList<Integer>();
        try {
            File file = new File(FILEPATH);
            file.createNewFile();
        } catch (Exception e) {
            e.printStackTrace();
        }
        updateData();
    }

    /**
     * Holt die Highscoretabelle vom Server
     * 
     * @param username
     * @param password
     * @return Fehlercode (0 - Dateneinholung erfolgreich
     *                   | 3 - Fehler im Client)
     */
    public int updateData() {
        try {
            allUsernames.clear();
            allHighscores.clear();
            
            File file = new File(FILEPATH);
            
            Scanner scanner = new Scanner(file);
            
            while (scanner.hasNext()) {
                allUsernames.add(scanner.nextLine());
                allHighscores.add(Integer.valueOf(scanner.nextLine()));
            }
            scanner.close();
        } catch (Exception e) {
            e.printStackTrace();
            return 3;
        }
        return 0;
    }

    /**
     * Fragt beim Server eine Highscoresetzung auf einen bestimmten Nickname an
     * 
     * @param username
     * @param newHighscore
     * @return Fehlercode (0 - Highscore setzen erfolgreich
     *                   | 3 - Fehler beim Speichern
     *                   | 4 - Nickname ist bereits höherer oder gleicher Highscore zugeordnet
     *                   | 5 - invalider Nutzername)
     */
    public int setHighscore(String username, int newHighscore) {
        username = username.trim();
        if (username.contains("§")) return 5;
            
        String nameTemp;
        int scoreTemp;
        
        for (int i = 0; i < getUsersAmount(); i++) {
            nameTemp = allUsernames.get(i);
            scoreTemp = allHighscores.get(i);
            
            if (nameTemp.equals(username)) {
                if (scoreTemp < newHighscore) {
                    allHighscores.remove(i);
                    allUsernames.remove(i);
                } else {
                    return 4;
                }
            }
        }
        
        boolean inserted = false;
        for (int i = 0; i < getUsersAmount() && !inserted; i++) {
            scoreTemp = allHighscores.get(i);

            if (scoreTemp < newHighscore) {
                allUsernames.add(i, username);
                allHighscores.add(i, newHighscore);
                inserted = true;
            }
        }

        if (getUsersAmount() == 0 || !inserted) {
            allUsernames.add(username);
            allHighscores.add(newHighscore);
        }


        try {
            File file = new File(FILEPATH);
            file.delete();
            file.createNewFile();

            BufferedWriter writer = new BufferedWriter(new FileWriter(FILEPATH));

            for (int i = 0; i < getUsersAmount(); i++) {
                writer.write(allUsernames.get(i) + "\n");
                writer.write(allHighscores.get(i).toString() + "\n");
            }

            writer.close();

        } catch (Exception e) {
            e.printStackTrace();
            return 3;
        }

        return 0;
    }

    /**
     * @param i
     * @return jeweiligen Benutzernamen aus der absteigenden Liste der höchsten
     *         Highscores
     */
    public String getFromNames(int i) {
        return allUsernames.get(i);
    }

    /**
     * @param i
     * @return jeweiligen Highscore aus der absteigenden Liste der höchsten
     *         Highscores
     */
    public int getFromHighscores(int i) {
        return allHighscores.get(i);
    }

    /**
     * @return Anzahl der Einträge in der Datenbank
     */
    public int getUsersAmount() {
        return allUsernames.size();
    }

    /**
     * @return Highscore für bestimmten User
     */
    public int getHighscore(String username) {
        for (int i = 0; i < getUsersAmount(); i++) {
            if (allUsernames.get(i).equals(username)) {
                return allHighscores.get(i);
            }
        }
        return -1;
    }
}