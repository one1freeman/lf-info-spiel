package de.gmi.lkinfo.roguelike.database;

public class Test {
    public static void main(String[] args) {
        Database db = new Database();
        System.out.println(db.getData("Marco", "sussus"));
        System.out.println(db.getHighscore());
        for (int i = 0; i < db.getHighscoresLength(); i++) {
            System.out.println(db.getFromNames(i) + " - " + db.getFromHighscores(i));
        }

    }
}
