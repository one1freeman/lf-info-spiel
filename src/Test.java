import java.sql.SQLException;

public class Test {
    Database database;
    public Test() {
        this.database = new Database();
    }

    public static void main(String[] args) throws SQLException{
        Test test = new Test();
        System.out.println(test.database.getHighscore("Marco", "passwort123"));
    }
}
