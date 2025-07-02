package de.gmi.lkinfo.roguelike.database;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.ArrayList;

/**
 * @author Gerry
 */
public class DatabaseClient {
    
    private boolean loggedIn;
    
    private int highscore;
    private ArrayList<String> allUsernames;
    private ArrayList<Integer> allHighscores;

    private Socket socket;
    private DataInputStream input;
    private DataOutputStream output;

    private static String HOST = "192.168.178.62";
    private static int PORT = 33060;

    public DatabaseClient() {
        this.loggedIn = false;

        this.allUsernames = new ArrayList<>();
        this.allHighscores = new ArrayList<>();
    }

    public int updateData(String username, String password) {
        boolean connected = false;
        for (int i = 0; i < 3 && !connected; i++) {
            try {
                System.out.println("Trying to connect to host: " + HOST + " - Try: " + (i + 1));
                socket = new Socket(HOST, PORT);
                System.out.println("Connected to Server at: " + HOST);
                connected = true;

                input = new DataInputStream(System.in);

                output = new DataOutputStream(socket.getOutputStream());
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        if (!connected) {
            System.out.println("Failed to connect to Server at: " + HOST);
            return 1;
        }

        String line = "";
        try {
            output.writeUTF("Test!");
            output.writeUTF("End");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // while (!line.equals("End")) {
        //     try {
        //         line = input.readUTF();
        //         System.out.println(line);
        //     } catch (Exception e) {
        //         e.printStackTrace();
        //         return 1;
        //     }
        // }
        try {

            input.close();
            output.close();
            socket.close();
        }
        catch (IOException i) {

            i.printStackTrace();
        }

        return 0;
    }

    
    /** 
     * Registriert einen neuen Benutzer, insofern kein Benutzer mit diesem Benutzernamen existiert.
     * @param username
     * @param password
     * @return Fehlercode
     */
    public int createUser(String username, String password) {
        return 1;
    }
    
    
    /** 
     * Schreibt einen neuen Highscore in die Datenbank, überprüft NICHT ob der neue Wert größer ist.
     * @param highscore
     * @return Fehlercode
     */
    public int setHighscore(int highscore){
        return 1;
    }

    
    /** 
     * @param i
     * @return jeweiligen Benutzernamen aus der absteigenden Liste der höchsten Highscores
     */
    public String getFromNames(int i) {
        return this.allUsernames.get(i);
    }
    
    
    /** 
     * @param i
     * @return jeweiligen Highscore aus der absteigenden Liste der höchsten Highscores
     */
    public int getFromHighscores(int i) {
        return this.allHighscores.get(i);
    }

    
    /** 
     * @return Anzahl der Einträge in die Datenbank, d.h. Anzahl der User.
     */
    public int getUsersAmount() {
        return this.allHighscores.size();
    }

    
    /** 
     * @return eigener Highscore
     */
    public int getHighscore() {
        return this.highscore;
    }

    
    /** 
     * @return "Angemeldet"-Status
     */
    public boolean getLoggedIn() {
        return this.loggedIn;
    }
}