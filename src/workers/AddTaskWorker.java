package workers;

import db.Database;

import javax.swing.*;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AddTaskWorker extends SwingWorker<Boolean, Void> {

    private JLabel statusLabel;
    private JTextField titleField;
    private JTextArea descField;
    private JButton addButton;
    private Runnable reloadAction;

    public AddTaskWorker(JLabel status, JTextField title, JTextArea desc,
                         JButton addButton, Runnable reloadAction) {
        this.statusLabel = status;
        this.titleField = title;
        this.descField = desc;
        this.addButton = addButton;
        this.reloadAction = reloadAction;
    }

    @Override
    protected Boolean doInBackground() throws Exception {
        String sql = "INSERT INTO tasks(title, description, is_done) VALUES (?, ?, ?)";

        try (Connection conn = Database.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, titleField.getText());
            ps.setString(2, descField.getText());
            ps.setBoolean(3, false);

            ps.executeUpdate();
            return true;
        }
    }

    @Override
    protected void done() {
        try {
            boolean ok = get();
            if (ok) {
                statusLabel.setText("Zadanie dodane.");
                reloadAction.run();
            } else {
                statusLabel.setText("Błąd dodawania.");
            }
        } catch (Exception e) {
            statusLabel.setText("Błąd w AddTaskWorker.");
            e.printStackTrace();
        } finally {
            addButton.setEnabled(true);
        }
    }
}
