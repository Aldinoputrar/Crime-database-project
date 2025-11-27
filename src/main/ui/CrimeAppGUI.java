package ui;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Image;
import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

import javax.swing.BorderFactory;
import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextField;

import ca.ubc.cs.ExcludeFromJacocoGeneratedReport;
import model.CrimeDatabase;
import model.CrimeRecord;
import model.Event;
import model.EventLog;
import persistence.JsonReader;
import persistence.JsonWriter;

@ExcludeFromJacocoGeneratedReport
public class CrimeAppGUI extends JFrame {
    private static final String JSON_STORE = "./data/crimeDatabase.json";
    private JsonWriter jsonWriter;
    private JsonReader jsonReader;

    private static final int WIDTH = 800;
    private static final int HEIGHT = 600;
    private CrimeDatabase crimes;
    private JPanel mainPanel;
    private CardLayout cardLayout;
    private JPanel viewCrimesPanel;
    private JPanel unsolvedCrimesPanel;

    // EFFECTS: creates the main window of the application
    public CrimeAppGUI() {
        crimes = new CrimeDatabase();
        jsonWriter = new JsonWriter(JSON_STORE);
        jsonReader = new JsonReader(JSON_STORE);

        setTitle("Crime Records Manager");

        setDefaultCloseOperation(DO_NOTHING_ON_CLOSE);
        setupWindowCloseListener();
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setLayout(new BorderLayout());

        setupMainPanels();

        setSize(WIDTH, HEIGHT);
        setLocationRelativeTo(null);
        setVisible(true);
    }

    // MODIFIES: this
    // EFFECTS: sets up a listener that prints event log when window closes
    private void setupWindowCloseListener() {
        addWindowListener(new AppCloseListener(this));
    }

    // MODIFIES: this
    // EFFECTS: sets up card layout and all panels
    private void setupMainPanels() {
        cardLayout = new CardLayout();
        mainPanel = new JPanel();
        mainPanel.setLayout(cardLayout);

        JPanel welcomePanel = createWelcomePanel();
        JPanel menuPanel = createMenuPanel();
        JPanel addCrimePanel = createAddCrimePanel();

        mainPanel.add(welcomePanel, "WELCOME");
        mainPanel.add(menuPanel, "MENU");
        mainPanel.add(addCrimePanel, "ADD");

        add(mainPanel, BorderLayout.CENTER);
        cardLayout.show(mainPanel, "WELCOME");
    }

    // EFFECTS: creates the home menu panel
    private JPanel createMenuPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));
        
        addMenuButtons(panel);
        panel.add(createLogo());
        
        return panel;
    }

    // EFFECTS: creates and adds all menu buttons to the panel
    private void addMenuButtons(JPanel panel) {
        panel.add(createAddButton());
        panel.add(createViewButton());
        panel.add(createViewUnsolvedButton());
        panel.add(createSearchButton());
        panel.add(createSaveButton());
        panel.add(createLoadButton());
    }

    // EFFECTS: creates the add crime record button
    private JButton createAddButton() {
        JButton button = new JButton("Add new Crime Record");
        button.addActionListener(e -> cardLayout.show(mainPanel, "ADD"));
        return button;
    }

    // EFFECTS: creates the view all crimes button
    private JButton createViewButton() {
        JButton button = new JButton("View All Crime Records");
        button.addActionListener(e -> {
            mainPanel.add(createViewCrimesPanel(), "VIEW");
            cardLayout.show(mainPanel, "VIEW");
        });
        return button;
    }

    // EFFECTS: creates the view unsolved crimes button
    private JButton createViewUnsolvedButton() {
        JButton button = new JButton("View Unsolved Crimes");
        button.addActionListener(e -> {
            mainPanel.add(createViewUnsolvedCrimesPanel(), "UNSOLVED");
            cardLayout.show(mainPanel, "UNSOLVED");
        });
        return button;
    }

    // EFFECTS: creates the search crimes button
    private JButton createSearchButton() {
        JButton button = new JButton("Search Crimes");
        button.addActionListener(e -> {
            mainPanel.add(createSearchCrimesPanel(), "SEARCH");
            cardLayout.show(mainPanel, "SEARCH");
        });
        return button;
    }

    // EFFECTS: creates the save records button
    private JButton createSaveButton() {
        JButton button = new JButton("Save Records");
        button.addActionListener(e -> saveCrimeDatabase());
        return button;
    }

    // EFFECTS: creates the load records button
    private JButton createLoadButton() {
        JButton button = new JButton("Load Records");
        button.addActionListener(e -> loadCrimeDatabase());
        return button;
    }

    // EFFECTS: creates the logo label
    private JLabel createLogo() {
        JLabel logo = new JLabel(loadImage("crime.png", 100, 100));
        logo.setHorizontalAlignment(JLabel.CENTER);
        return logo;
    }

    // EFFECTS: returns a panel that provides UI components for adding a new crime record
    private JPanel createAddCrimePanel() {
        JPanel panel = new JPanel(new GridLayout(10, 1));

        JTextField typeField = new JTextField();
        JTextField locationField = new JTextField();
        JTextField dateField = new JTextField();
        JTextField descriptionField = new JTextField();

        panel.add(new JLabel("Crime Type:"));
        panel.add(typeField);
        panel.add(new JLabel("Location:"));
        panel.add(locationField);
        panel.add(new JLabel("Date (YYYY-MM-DD):"));
        panel.add(dateField);
        panel.add(new JLabel("Description:"));
        panel.add(descriptionField);

        JButton addButton = new JButton("Add Crime Record");
        JButton backButton = new JButton("Back to Menu");

        addButton.addActionListener(e ->
                handleAddCrime(typeField, locationField, dateField, descriptionField));

        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));

        panel.add(addButton);
        panel.add(backButton);

        return panel;
    }

    // MODIFIES: this
    // EFFECTS: Add action to add Button (create the crimes)
    private void handleAddCrime(JTextField typeField,
                                JTextField locationField,
                                JTextField dateField,
                                JTextField descriptionField) {

        String type = typeField.getText().trim();
        String location = locationField.getText().trim();
        String dateText = dateField.getText().trim();
        String description = descriptionField.getText().trim();

        if (type.isEmpty() || location.isEmpty() || dateText.isEmpty()) {
            JOptionPane.showMessageDialog(this,
                    "Please fill in type, location, and date.",
                    "Missing Information",
                    JOptionPane.ERROR_MESSAGE);
            return;
        }

        LocalDate date = parseDateOrShowError(dateField.getText());
        if (date == null) {
            return;
        }

        CrimeRecord record = new CrimeRecord(type, location, date);
        record.setDescription(description);
        crimes.addCrimeRecord(record);

        JOptionPane.showMessageDialog(this,
                "Crime Record Added Successfully",
                "Success",
                JOptionPane.INFORMATION_MESSAGE);
    }

    // EFFECTS: parse Date if the format matched, otherwise shows an error message
    private LocalDate parseDateOrShowError(String text) {
        try {
            return LocalDate.parse(text.trim());
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                    "Invalid date format. Please use YYYY-MM-DD",
                    "Date Error",
                    JOptionPane.ERROR_MESSAGE);
            return null;
        }
    }

    // EFFECTS: returns a panel that displays all crime records in the database
    private JPanel createViewCrimesPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("All Crime Records", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title, BorderLayout.NORTH);

        panel.add(buildCrimeListPanel(), BorderLayout.CENTER);

        JButton backButton = new JButton("Back to Menu");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        panel.add(backButton, BorderLayout.SOUTH);

        return panel;
    }

    // EFFECTS: builds and returns the scrollable panel containing all crime entries (Helper)
    private JScrollPane buildCrimeListPanel() {
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new GridLayout(0, 1)); 

        if (crimes.getAllCrimes().isEmpty()) {
            return new JScrollPane(makeEmptyState("No crime records found."));
        } else {
            for (CrimeRecord r : crimes.getAllCrimes()) {
                listPanel.add(buildCrimeItem(r));
            }
        }

        return new JScrollPane(listPanel);
    }

    // EFFECTS: builds and returns the scrollable panel containing all crime entries (Helper)
    private JScrollPane buildCrimeListPanel(List<CrimeRecord> list) {
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new GridLayout(0, 1)); 

        if (list.isEmpty()) {
            return new JScrollPane(makeEmptyState("No crime records found."));
        } else {
            for (CrimeRecord r : list) {
                listPanel.add(buildCrimeItem(r));
            }
        }

        return new JScrollPane(listPanel);
    }

    // EFFECTS: builds a single crime entry panel
    private JPanel buildCrimeItem(CrimeRecord r) {
        
        JPanel item = new JPanel(new GridLayout(0, 1));
        item.setBorder(BorderFactory.createEmptyBorder(10,10,10,10));

        item.add(new JLabel("Type: " + r.getType()));
        item.add(new JLabel("Location: " + r.getLocation()));
        item.add(new JLabel("Date: " + r.getDate()));
        item.add(new JLabel("Description: " + r.getDescription()));
        item.add(makeStatusIcon(r.getSolvedStatus()));

        buildMarkSolvedSection(r, item);

        return item;
    }    
    
    // MODIFIES: this
    // EFFECTS: adds the status label and "Mark As Solved" button (if needed)
    private void buildMarkSolvedSection(CrimeRecord r, JPanel itemPanel) {

        JLabel statusLabel = new JLabel("Status: " + (r.getSolvedStatus() ? "SOLVED" : "UNSOLVED"));
        itemPanel.add(statusLabel);

        if (!r.getSolvedStatus()) {
            JButton solveButton = new JButton("Mark As Solved");

            solveButton.addActionListener(e -> {
                r.markAsSolved();
                showImagePopup("checked.png", "Crime Marked As Solved!");
                        
                refreshViewCrimesPanel();
                refreshViewUnsolvedCrimesPanel();

            });
            itemPanel.add(solveButton);
        }
    }

    // MODIFIES: this
    // EFFECTS: refresh the view crime panels after changes are made
    private void refreshViewCrimesPanel() {
        if (viewCrimesPanel != null) {
            mainPanel.remove(viewCrimesPanel);
        }

        viewCrimesPanel = createViewCrimesPanel();
        mainPanel.add(viewCrimesPanel, "VIEW");

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    // EFFECTS: returns a panel that displays all unsolved crime records in the database
    private JPanel createViewUnsolvedCrimesPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("All Unsolved Crime Records", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title, BorderLayout.NORTH);

        panel.add(buildUnsolvedCrimeListPanel(), BorderLayout.CENTER);

        JButton backButton = new JButton("Back to Menu");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        panel.add(backButton, BorderLayout.SOUTH);

        return panel;
    }

    // EFFECTS: builds and returns the scrollable panel containing all unsolved crime entries (helper)
    private JScrollPane buildUnsolvedCrimeListPanel() {
        JPanel listPanel = new JPanel();
        listPanel.setLayout(new GridLayout(0, 1));

        if (crimes.getUnsolvedCrimes().isEmpty()) {
            return new JScrollPane(makeEmptyState("No unsolved crime record found."));
        } else {
            for (CrimeRecord r : crimes.getUnsolvedCrimes()) {
                listPanel.add(buildCrimeItem(r));
            }
        }

        return new JScrollPane(listPanel);
    }

    // EFFECTS: refresh the view unsolved crime panel after changes are made
    private void refreshViewUnsolvedCrimesPanel() {
        if (unsolvedCrimesPanel != null) {
            mainPanel.remove(unsolvedCrimesPanel);
        }

        unsolvedCrimesPanel = createViewUnsolvedCrimesPanel();
        mainPanel.add(unsolvedCrimesPanel, "UNSOLVED");

        mainPanel.revalidate();
        mainPanel.repaint();
    }

    // EFFECTS: returns a panel that displays all crime records based on keyword
    private JPanel createSearchCrimesPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Search Crime Records", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title, BorderLayout.NORTH);

        JPanel resultsCrimes = new JPanel(new BorderLayout());
        JPanel topBar = makeSearchTopBar(resultsCrimes);
        panel.add(topBar, BorderLayout.NORTH);
        panel.add(resultsCrimes, BorderLayout.CENTER);

        JButton backButton = new JButton("Back to Menu");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        panel.add(backButton, BorderLayout.SOUTH);

        return panel;
    }

    // EFFECTS: creates a top bar for searching crimes (helper)
    private JPanel makeSearchTopBar(JPanel resultsPanel) {
        JPanel topBar = new JPanel(new FlowLayout());

        JLabel searchIcon = new JLabel(loadImage("search.png", 24, 24));
        JTextField searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");

        topBar.add(searchIcon);
        topBar.add(searchField);
        topBar.add(searchButton);

        searchButton.addActionListener(e -> 
                    updateSearchResults(searchField.getText().trim().toLowerCase(), resultsPanel));

        return topBar;
    }

    // MODIFIES: this
    // EFFECTS: search the results 
    private void updateSearchResults(String keyword, JPanel resultsPanel) {
        resultsPanel.removeAll();

        if (keyword.isEmpty()) {
            resultsPanel.add(new JLabel("Please enter a keyword.", JLabel.CENTER));
        } else {
            List<CrimeRecord> results = crimes.searchByKeyword(keyword);

            if (results.isEmpty()) {
                resultsPanel.add(makeEmptyState("No matching crime records found."));
            } else {
                resultsPanel.add(buildCrimeListPanel(results), BorderLayout.CENTER);
            }
        }

        resultsPanel.revalidate();
        resultsPanel.repaint();
    }

    // EFFECTS: Crate A Panel with Continue button and Welcoming message
    private JPanel createWelcomePanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel label = new JLabel("Welcome to Crime Records Manager", JLabel.CENTER);
        label.setFont(new Font("Arial", Font.BOLD, 20));

        JButton continueButton = new JButton("Continue");
        continueButton.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));

        JLabel pic = new JLabel(loadImage("crimeScene.png", 200, 200));
        pic.setHorizontalAlignment(JLabel.CENTER);

        panel.add(label, BorderLayout.NORTH);
        panel.add(continueButton, BorderLayout.SOUTH);
        panel.add(pic, BorderLayout.CENTER);

        return panel;
    }

    // MODIFIES: this
    // EFFECTS: save the crime database to file
    private void saveCrimeDatabase() {
        try {
            jsonWriter.open();
            jsonWriter.write(crimes);
            jsonWriter.close();
            showImagePopup("checked.png", "Crime records successfully saved!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                        "Unable to save to file: " + JSON_STORE,
                        "Save Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

    // MODIFIES: this
    // EFFECTS: loads the crime database from file
    private void loadCrimeDatabase() {
        try {
            crimes = jsonReader.read();

            refreshViewCrimesPanel();
            refreshViewUnsolvedCrimesPanel();

            JOptionPane.showMessageDialog(this,
                    "Crime records successfully saved!",
                    "Save Successful",
                    JOptionPane.INFORMATION_MESSAGE);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(this,
                    "Unable to save to file: " + JSON_STORE,
                    "Save Error",
                    JOptionPane.ERROR_MESSAGE);        
        }
    }

    // EFFECTS: load image from the file
    private ImageIcon loadImage(String fileName, int w, int h) {
        String path = "./images/" + fileName;
        ImageIcon icon = new ImageIcon(path);
        Image scaled = icon.getImage().getScaledInstance(w, h, Image.SCALE_SMOOTH);
        return new ImageIcon(scaled);
    }

    // EFFECTS: returns a centered panel showing an image and message
    private JPanel makeEmptyState(String msg) {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel img = new JLabel(loadImage("emptyFile.png",150, 150));
        img.setHorizontalAlignment(JLabel.CENTER);

        JLabel lbl = new JLabel(msg, JLabel.CENTER);

        panel.add(img, BorderLayout.CENTER);
        panel.add(lbl, BorderLayout.SOUTH);

        return panel;
    }

    // EFFECTS: returns the icon for solved/unsolved status
    private JLabel makeStatusIcon(boolean solved) {
        if (solved) {
            return new JLabel(loadImage("solved.png", 50, 50));
        } else {
            return new JLabel(loadImage("puzzle-piece.png", 50, 50));
        }
    }

    // EFFECTS: shows a popup with an icon and text
    private void showImagePopup(String imgName, String msg) {
        JPanel panel = new JPanel();
        panel.add(new JLabel(loadImage(imgName, 40, 40)));
        panel.add(new JLabel(msg));

        JOptionPane.showMessageDialog(this, panel, "Info", 
                JOptionPane.INFORMATION_MESSAGE);
    }

    // EFFECTS: prints all events in the EventLog to the console when program exits
    public void printEventLog() {
        for (Event next : EventLog.getInstance()) {
            System.out.println(next.toString());
        }
    }
    
    public static void main(String[] args) {
        new CrimeAppGUI();
    }
}
