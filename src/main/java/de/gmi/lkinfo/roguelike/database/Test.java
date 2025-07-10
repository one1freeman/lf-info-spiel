package de.gmi.lkinfo.roguelike.database;

public class Test {
    public static void main(String[] args) {

        DatabaseClient db = new DatabaseClient();
        db.setHighscore("IchGingWieEinAegypterHabMitTaubenGeweintWarEinVodooKindWieEinRollenderSteinImDornenWaldSangMariaFürMichIchStarbInDeinenArmenBochum84IchLießDieSonneNieUntergehen", 1000);
        db.updateData();

        for (int i = 0; i < db.getUsersAmount(); i++) {
            System.out.println(db.getFromNames(i) + " - " + db.getFromHighscores(i));
        }
    }
}
