package ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.Font;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.CrimeDatabase;

@ExcludeFromJacocoGeneratedReport
public class CrimeAppGUI extends JFrame {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private CrimeDatabase crimes;

    // EFFECTS: creates the main window of the application
    public CrimeAppGUI() {
        crimes = new CrimeDatabase();

        setTitle("Crime Records Manager");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setLayout(new BorderLayout());

        add(createWelcomePanel(), BorderLayout.CENTER);

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private JPanel createWelcomePanel() {
        JPanel panel = new JPanel();
        JLabel label = new JLabel("Welcome to Crime Records Manager");
        label.setFont(new Font("Arial", Font.BOLD, 20));
        panel.add(label);
        return panel;
    }

    public static void main(String[] args) {
        new CrimeAppGUI();
    }
}
