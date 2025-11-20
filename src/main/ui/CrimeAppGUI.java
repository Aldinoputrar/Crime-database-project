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

        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setPreferredSize(new Dimension(WIDTH, HEIGHT));
        setLayout(new BorderLayout());

        setupMainPanels();

        setSize(WIDTH, HEIGHT);
        setLocationRelativeTo(null);
        setVisible(true);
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
        // JPanel viewPanel = createViewCrimesPanel();
        // JPanel viewUnsolvedPanel = createViewUnsolvedCrimesPanel();
        // JPanel searchCrimePanel = createSearchCrimesPanel();

        mainPanel.add(welcomePanel, "WELCOME");
        mainPanel.add(menuPanel, "MENU");
        mainPanel.add(addCrimePanel, "ADD");
        // mainPanel.add(viewPanel, "VIEW");
        // mainPanel.add(viewUnsolvedPanel, "UNSOLVED");
        // mainPanel.add(searchCrimePanel, "SEARCH");

        add(mainPanel, BorderLayout.CENTER);
        cardLayout.show(mainPanel, "WELCOME");
    }

    // EFFECTS: creates the home menu panel
    private JPanel createMenuPanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(3, 2));

        JButton addButton = new JButton("Add new Crime Record");
        JButton viewButton = new JButton("View All Crime Records");
        JButton viewUnsolvedBtn = new JButton("View Unsolved Crimes");
        JButton searchButton = new JButton("Search Crimes");
        JButton saveButton = new JButton("Save Records");
        JButton loadButton = new JButton("Load Records");

        JLabel logo = new JLabel(loadImage("crime.png", 100, 100));
        logo.setHorizontalAlignment(JLabel.CENTER);

        addButton.addActionListener(e -> cardLayout.show(mainPanel,"ADD"));
        viewButton.addActionListener(e -> {
            mainPanel.add(createViewCrimesPanel(), "VIEW");
            cardLayout.show(mainPanel, "VIEW");
        });
        viewUnsolvedBtn.addActionListener(e -> {
            mainPanel.add(createViewUnsolvedCrimesPanel(), "UNSOLVED");
            cardLayout.show(mainPanel, "UNSOLVED");
        });
        searchButton.addActionListener(e -> {
            mainPanel.add(createSearchCrimesPanel(), "SEARCH");
            cardLayout.show(mainPanel, "SEARCH");
        });
        saveButton.addActionListener(e -> saveCrimeDatabase());
        loadButton.addActionListener(e -> loadCrimeDatabase());

        panel.add(addButton);
        panel.add(viewButton);
        panel.add(viewUnsolvedBtn);
        panel.add(searchButton);
        panel.add(saveButton);
        panel.add(loadButton);
        panel.add(logo);

        return panel;
    }

    // EFFECTS: returns a panel that provides UI components for adding a new crime record
    @SuppressWarnings("methodlength")
    private JPanel createAddCrimePanel() {
        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(10, 1));

        JLabel typeLabel = new JLabel("Crime Type: ");
        JTextField typeField = new JTextField();

        JLabel locationLabel = new JLabel("Location: ");
        JTextField locationField = new JTextField();

        JLabel dateLabel = new JLabel("Date (YYYY-MM-DD):");
        JTextField dateField = new JTextField();

        JLabel descriptionLabel = new JLabel("Description: ");
        JTextField descriptionField = new JTextField();

        JButton addButton = new JButton("Add Crime Record");
        JButton backButton = new JButton("Back to Menu");

        addButton.addActionListener(e -> {
            String type = typeField.getText();
            String location = locationField.getText();
            String dateText =  dateField.getText();
            String description = descriptionField.getText();

            if (type.isEmpty() || location.isEmpty() || dateText.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Please fill in type, location, and date.",
                        "Missing Information",
                        JOptionPane.ERROR_MESSAGE);
                return; 
            }

            LocalDate date;
            try {
                date = LocalDate.parse(dateText);
            } catch (Exception ex) {
                JOptionPane.showMessageDialog(this, 
                        "Invalid date format. Please use YYYY-MM-DD", 
                        "Date Error", 
                        JOptionPane.ERROR_MESSAGE);
                return;
            }

            //Create the Crime record
            CrimeRecord record = new CrimeRecord(type, location,  date);
            record.setDescription(description);

            crimes.addCrimeRecord(record);

            JOptionPane.showMessageDialog(this, 
                    "Crimes Record Added Succesfully", 
                    "Success", 
                    JOptionPane.INFORMATION_MESSAGE);
        });

        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));

        panel.add(typeLabel);
        panel.add(typeField);
        panel.add(locationLabel);
        panel.add(locationField);
        panel.add(dateLabel);
        panel.add(dateField);
        panel.add(descriptionLabel);
        panel.add(descriptionField);
        panel.add(addButton);
        panel.add(backButton);

        return panel;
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
            // JLabel empty = new JLabel("No crime records found.", JLabel.CENTER);
            // listPanel.add(empty);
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
            // JLabel empty = new JLabel("No crime records found.", JLabel.CENTER);
            // listPanel.add(empty);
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
    
    // EFFECTS: adds the status label and "Mark As Solved" button (if needed)
    private void buildMarkSolvedSection(CrimeRecord r, JPanel itemPanel) {

        // Status label
        JLabel statusLabel = new JLabel("Status: " + (r.getSolvedStatus() ? "SOLVED" : "UNSOLVED"));
        itemPanel.add(statusLabel);

        if (!r.getSolvedStatus()) {
            JButton solveButton = new JButton("Mark As Solved");

            solveButton.addActionListener(e -> {
                r.markAsSolved();
                // JOptionPane.showMessageDialog(this, 
                //         "Crime Marked As Solved!", 
                //         "Updated", 
                //         JOptionPane.INFORMATION_MESSAGE);
                showImagePopup("checked.png", "Crime Marked As Solved!");
                        
                refreshViewCrimesPanel();
                refreshViewUnsolvedCrimesPanel();
            });
            itemPanel.add(solveButton);
        }
    }

    // EFFECTS: refresh the view crime panels after changes are made
    private void refreshViewCrimesPanel() {
        if (viewCrimesPanel != null) {
            mainPanel.remove(viewCrimesPanel);
        }

        viewCrimesPanel = createViewCrimesPanel();
        mainPanel.add(viewCrimesPanel, "VIEW");

        mainPanel.revalidate();
        mainPanel.repaint();
        cardLayout.show(mainPanel, "VIEW");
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
            // JLabel empty = new JLabel("No unsolved crime records found", JLabel.CENTER);
            // listPanel.add(empty);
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
        cardLayout.show(mainPanel, "UNSOLVED");
    }

    // EFFECTS: returns a panel that displays all crime records based on keyword
    private JPanel createSearchCrimesPanel() {
        JPanel panel = new JPanel(new BorderLayout());

        JLabel title = new JLabel("Search Crime Records", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 18));
        panel.add(title, BorderLayout.NORTH);

        // TOP INPUT BAR
        JPanel topBar = new JPanel(new FlowLayout());
        JLabel searchIcon = new JLabel(loadImage("search.png", 24, 24));
        topBar.add(searchIcon);

        JTextField searchField = new JTextField(20);
        JButton searchButton = new JButton("Search");
        
        topBar.add(new JPanel(new FlowLayout()));
        topBar.add(searchField);
        topBar.add(searchButton);
        panel.add(topBar, BorderLayout.NORTH);

        JPanel resultsCrimes = new JPanel(new BorderLayout());
        panel.add(resultsCrimes, BorderLayout.CENTER);

        JButton backButton = new JButton("Back to Menu");
        backButton.addActionListener(e -> cardLayout.show(mainPanel, "MENU"));
        panel.add(backButton, BorderLayout.SOUTH);

        searchButton.addActionListener(e -> {
            String keyword = searchField.getText().trim().toLowerCase();

            resultsCrimes.removeAll();

            if (keyword.isEmpty()) {
                resultsCrimes.add(new JLabel("Please enter a keyword.", JLabel.CENTER));
            } else {
                List<CrimeRecord> results = crimes.searchByKeyword(keyword);

                if (results.isEmpty()) {
                    // resultsCrimes.add(new JLabel("No matching crime records found.", JLabel.CENTER));
                    resultsCrimes.add(makeEmptyState("No matching crime records found."));
                } else {
                    resultsCrimes.add(buildCrimeListPanel(results), BorderLayout.CENTER);
                }
            }

            resultsCrimes.revalidate();
            resultsCrimes.repaint();
        });

        return panel;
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

    // EFFECTS: save the crime database to file
    private void saveCrimeDatabase() {
        try {
            jsonWriter.open();
            jsonWriter.write(crimes);
            jsonWriter.close();
            // JOptionPane.showMessageDialog(this,
            //         "Crime records successfully saved!",
            //         "Save Successful",
            //         JOptionPane.INFORMATION_MESSAGE);
            showImagePopup("checked.png", "Crime records successfully saved!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(this,
                        "Unable to save to file: " + JSON_STORE,
                        "Save Error",
                    JOptionPane.ERROR_MESSAGE);
        }
    }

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
            return new JLabel(loadImage("solved.png", 20, 20));
        } else {
            return new JLabel(loadImage("puzzle-piece.png", 20, 20));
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

    public static void main(String[] args) {
        new CrimeAppGUI();
    }
}
