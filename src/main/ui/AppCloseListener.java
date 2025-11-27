package ui;

import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

public class AppCloseListener extends WindowAdapter {

    private final CrimeAppGUI app;

    // EFFECTS: creates a new AppCloseListener that will close the Crime App
    public AppCloseListener(CrimeAppGUI app) {
        this.app = app;
    }

    // MODIFIES: this
    // EFFECTS: prints all logged events and close the window
    @Override
    public void windowClosing(WindowEvent e) {
        app.printEventLog();
        System.exit(0);
    }
}
