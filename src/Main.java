import ui.MainWindow;
import db.Database;

public class Main {
    public static void main(String[] args) {
        Database.init();

        javax.swing.SwingUtilities.invokeLater(() -> {
            new MainWindow().setVisible(true);
        });
    }
}
