package de.gmi.lkinfo.roguelike.database;

public class Test {
    public static void main(String[] args) {

        Database db = new DatabaseLocal();
        System.out.println(
            "highscore: " +
            db.setHighscore("amogus", 120)
        );
        System.out.println(
            "updateData: " +
            db.updateData()
        );

        System.out.println(
            "Anzahl: " + 
            db.getUsersAmount()
            );

        for (int i = 0; i < db.getUsersAmount(); i++) {
            System.out.println(db.getFromNames(i) + " - " + db.getFromHighscores(i));
        }
    }
}
