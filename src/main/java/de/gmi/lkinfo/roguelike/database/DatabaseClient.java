package de.gmi.lkinfo.roguelike.database;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.net.Socket;
import java.util.ArrayList;

/**
 * @author Gerry
 */
public class DatabaseClient {

    private ArrayList<String> allUsernames;
    private ArrayList<Integer> allHighscores;

    private Socket socket;
    private DataInputStream in;
    private DataOutputStream out;

    private static String HOST = "192.168.178.62";
    private static int PORT = 33060;

    public DatabaseClient() {
        this.allUsernames = new ArrayList<>();
        this.allHighscores = new ArrayList<>();
    }

    /**
     * Holt die Highscoretabelle vom Server
     * 
     * @param username
     * @param password
     * @return Fehlercode (0 - Dateneinholung erfolgreich
     *                   | 1 - Verbindung nicht möglich
     *                   | 2 - Fehler auf dem Server
     *                   | 3 - Fehler im Client)
     */
    public int updateData() {
        int error = 0;

        // Fehler falls verbindung nicht möglich
        if (!connect(1)) {
            System.out.println("Failed to connect to Server at: " + HOST);
            return 1;
        }

        
        try {
            // Anfrage senden
            out.writeUTF("$start");
            out.writeUTF("$getdata");
            
            allUsernames.clear();
            allHighscores.clear();
            
            String line = "";
            line = in.readUTF();

            // Fehler falls Fehler auf Server
            if (line.equals("1002")) {
                error = 2;
            } else {
                while (!line.equals("$endusernames")) {
                    System.out.println(line);
                    allUsernames.add(line);
    
                    line = in.readUTF();
                }
    
                line = in.readUTF();
                while (!line.equals("$endhighscores")) {
                    System.out.println(line);
                    allHighscores.add(Integer.parseInt(line));
    
                    line = in.readUTF();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            error = 3;
        }

        // Verbindung schließen
        try {
            in.close();
            out.close();
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
            return 3;
        }

        return error;
    }

    /**
     * Fragt eine Highscoresetzung auf einen bestimmten Nickname an
     * 
     * @param username
     * @param newHighscore
     * @return Fehlercode (0 - Highscore setzen erfolgreich
     *                   | 1 - Verbindung nicht möglich
     *                   | 2 - Fehler auf dem Server
     *                   | 3 - Fehler im Client
     *                   | 4 - Nickname ist bereits höherer Highscore zugeordnet)
     */
    public int setHighscore(String username, int newHighscore) {// Fehler falls verbindung nicht möglich
        int error = 0;
        
        // Fehler falls verbindung nicht möglich
        if (!connect(1)) {
            System.out.println("Failed to connect to Server at: " + HOST);
            return 1;
        }
        
        try {
            // Anfrage senden
            out.writeUTF("$start");
            out.writeUTF("$sethighscore");
            out.writeUTF(username);
            out.writeUTF(String.valueOf(newHighscore));

            // Antwort verarbeiten
            String line = in.readUTF();
            error = Integer.parseInt(line) - 1000;
        } catch (Exception e) {
            e.printStackTrace();
            error = 3;
        }

        // Verbindung schließen
        try {
            in.close();
            out.close();
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
            return 3;
        }

        return error;
    }

    /**
     * @param i
     * @return jeweiligen Benutzernamen aus der absteigenden Liste der höchsten
     *         Highscores
     */
    public String getFromNames(int i) {
        return this.allUsernames.get(i);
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
     * @return Anzahl der Einträge in die Datenbank
     */
    public int getUsersAmount() {
        return allUsernames.size();
    }

    /**
     * @return Highscore für bestimmten User
     */
    public int getHighscore(String username) {
        for (int i = 0; i < allUsernames.size(); i++) {
            if (allUsernames.get(i).equals(username)) {
                return allHighscores.get(i);
            }
        }
        return 0;
    }

    /**
     * Versucht [tries]-mal mit dem Server zu verbinden und setzt die benötigten I/O streams
     * @param tries
     * @return verbunden?
     */
    private boolean connect(int tries) {
        for (int i = 0; i < tries; i++) {
            try {
                System.out.println("Trying to connect to host: " + HOST + " - Try: " + (i + 1));
                socket = new Socket(HOST, PORT);
                System.out.println("Connected to Server at: " + HOST);

                in = new DataInputStream(System.in);

                out = new DataOutputStream(socket.getOutputStream());
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }
}