import database.DatabaseInitializer;
import ui.StudentManagement;

public class Main {

    public static void main(String[] args) {

        DatabaseInitializer.initializeDatabase();

        StudentManagement app = new StudentManagement();

        app.start();
    }
}