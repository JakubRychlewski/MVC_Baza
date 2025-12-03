package ui;

import model.Task;
import workers.AddTaskWorker;
import workers.LoadTasksWorker;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MainWindow extends JFrame {

    private JTable table;
    private JLabel status;
    private JButton loadButton;
    private JButton addButton;
    private JTextField titleField;
    private JTextArea descField;

    public MainWindow() {
        setTitle("Task Manager");
        setSize(700, 500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // --- Tabela ---
        table = new JTable(new DefaultTableModel(
                new Object[]{"ID", "Tytuł", "Opis", "Zakończone"}, 0
        ));
        add(new JScrollPane(table), BorderLayout.CENTER);

        // --- Panel boczny ---
        JPanel side = new JPanel();
        side.setLayout(new BoxLayout(side, BoxLayout.Y_AXIS));

        loadButton = new JButton("Wczytaj Zadania");
        addButton = new JButton("Dodaj Zadanie");

        titleField = new JTextField();
        descField = new JTextArea(5, 20);

        side.add(new JLabel("Tytuł:"));
        side.add(titleField);
        side.add(new JLabel("Opis:"));
        side.add(new JScrollPane(descField));
        side.add(addButton);
        side.add(loadButton);

        add(side, BorderLayout.EAST);

        // --- Status ---
        status = new JLabel("Gotowe.");
        add(status, BorderLayout.SOUTH);

        // --- LISTENERY ---

        loadButton.addActionListener(e -> {
            loadButton.setEnabled(false);
            status.setText("Ładowanie danych...");

            new LoadTasksWorker(status, loadButton, table).execute();
        });

        addButton.addActionListener(e -> {
            addButton.setEnabled(false);
            status.setText("Dodawanie...");

            Runnable reload = () -> loadButton.doClick();

            new AddTaskWorker(status, titleField, descField, addButton, reload)
                    .execute();
        });
    }
}
