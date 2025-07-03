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
    private DataInputStream input;
    private DataOutputStream output;

    private static String HOST = "192.168.178.62";
    private static int PORT = 33060;

    public DatabaseClient() {
        this.allUsernames = new ArrayList<>();
        this.allHighscores = new ArrayList<>();
    }

    /**
     * 
     * @param username
     * @param password
     * @return Fehlercode (0 - Dateneinholung erfolgreich
     *                   | 1 - Verbindung nicht möglich)
     */
    public int updateData() {
        int error = 0;

        // Fehler falls verbindung nicht möglich
        if (!connect(1)) {
            System.out.println("Failed to connect to Server at: " + HOST);
            return 1;
        }

        String line = "";

        // Anfrage senden
        try {
            output.writeUTF("$start");
            output.writeUTF("$getdata");
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Antwort verarbeiten
        try {
            allUsernames.clear();
            allHighscores.clear();

            line = input.readUTF();
            while (!line.equals("$endusernames")) {
                System.out.println(line);
                allUsernames.add(line);

                line = input.readUTF();
            }

            line = input.readUTF();
            while (!line.equals("$endhighscores")) {
                System.out.println(line);
                allHighscores.add(Integer.parseInt(line));

                line = input.readUTF();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Verbindung schließen
        try {
            input.close();
            output.close();
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return error;
    }

    /**
     * Registriert einen neuen Benutzer, insofern kein Benutzer mit diesem
     * Benutzernamen existiert.
     * 
     * @param username
     * @param password
     * @return Fehlercode (0 - Highscore setzen erfolgreich
     *                   | 1 - Verbindung nicht möglich
     *                   | 2 - Nickname hat bereits höheren Highscore)
     */
    public int setHighscore(String username, int newHighscore) {
        int error = 0;

        // Fehler falls verbindung nicht möglich
        if (!connect(1)) {
            System.out.println("Failed to connect to Server at: " + HOST);
            return 1;
        }

        
        // Anfrage senden
        try {
            output.writeUTF("$start");
            output.writeUTF("$sethighscore");
            output.writeUTF(username);
            output.writeUTF(String.valueOf(newHighscore));
        } catch (Exception e) {
            e.printStackTrace();
        }

        try {
            String line = input.readUTF();
            error = Integer.parseInt(line) - 200;
        } catch (Exception e) {
            e.printStackTrace();
        }

        // Verbindung schließen
        try {
            input.close();
            output.close();
            socket.close();
        } catch (Exception e) {
            e.printStackTrace();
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

                input = new DataInputStream(System.in);

                output = new DataOutputStream(socket.getOutputStream());
                return true;
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        return false;
    }
}