package workers;

import db.Database;
import model.Task;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LoadTasksWorker extends SwingWorker<List<Task>, Void> {

    private JLabel statusLabel;
    private JButton loadButton;
    private JTable table;

    public LoadTasksWorker(JLabel statusLabel, JButton loadButton, JTable table) {
        this.statusLabel = statusLabel;
        this.loadButton = loadButton;
        this.table = table;
    }

    @Override
    protected List<Task> doInBackground() throws Exception {
        Thread.sleep(4000); // sztuczne spowolnienie

        List<Task> tasks = new ArrayList<>();

        String sql = "SELECT * FROM tasks";

        try (Connection conn = Database.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                tasks.add(new Task(
                        rs.getInt("id"),
                        rs.getString("title"),
                        rs.getString("description"),
                        rs.getBoolean("is_done")
                ));
            }
        }

        return tasks;
    }

    @Override
    protected void done() {
        try {
            List<Task> tasks = get();

            DefaultTableModel model = (DefaultTableModel) table.getModel();
            model.setRowCount(0); // czyścimy tabelę

            for (Task t : tasks) {
                model.addRow(new Object[]{
                        t.getId(),
                        t.getTitle(),
                        t.getDescription(),
                        t.isDone()
                });
            }

            statusLabel.setText("Gotowe. Wczytano " + tasks.size() + " zadań.");
            loadButton.setEnabled(true);

        } catch (Exception e) {
            statusLabel.setText("Błąd wczytywania.");
            loadButton.setEnabled(true);
            e.printStackTrace();
        }
    }
}
