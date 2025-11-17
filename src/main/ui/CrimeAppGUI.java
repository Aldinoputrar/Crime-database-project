package ui;

import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JFrame;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;

@ExcludeFromJacocoGeneratedReport
public class CrimeAppGUI extends JFrame {
    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;

    // EFFECTS: creates the main window of the application
    public CrimeAppGUI() {
        setTitle("Crime Records Manager");

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setLayout(new BorderLayout());

        pack();
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        new CrimeAppGUI();
    }
}
