package de.gmi.lkinfo.roguelike.database;

public class Test {
    public static void main(String[] args) {
        String username = "MarcoNeu";
        String password = "etst";

        Database db = new Database();
        db.createUser(username, password);
        db.login(username, password);
        db.updateData();
        System.out.println(db.getFromHighscores(2));
    }
}
