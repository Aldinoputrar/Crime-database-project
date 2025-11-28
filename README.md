# Crime Records Management System

## Project Proposal

**What will the application do?**
This application will prodive a simple way to record, track, and manage 
crime records. Users can add detail about individual crime cases, store them
in a larger database, and later retrieve the information.

**who will use it?**
- Law enforcement staff
- police departments
- Researchers who want to view trends in crime data

**Why is this project interest me?**
I really enjoy watching crime and forensic shows, and that got me interested in
how cases are actually tracked and organized in real life. Doing this project 
feels fun because it is related to something that I already like, but at the 
same time it is useful since a crime records system help people by keeping crime
information organized and easier to analyze.

## User Stories
- As a user, I want to be able to add new crime records to crime databaseX
- As a user, I want to be able to view a list of all recorded crimes in the system
- As a user, I want to be able to search for crimes by type or location 
- As a user, I want to be able to mark a crime record as solved or unsolved
- As a user, I want to be able to save my crime records so that the data is not lost after closing the program
- As a user, I want to be able to load my previously saved crime records when I start the program again

## GUI User stories
- As a user, I want to see a panel showing all crime records currently stored in the crime database.
- As a user, I want to add a new crime record using a form in the GUI.
- As a user, I want to mark a crime record as solved in the view panel of GUI.
- As a user, I want to view a subset of crime records that meet a certain condition (based on a certain type)
- As a user, I want to save the state of my crime database to file through the GUI.
- As a user, I want to load my crime database from file through the GUI.
- As a user, I want a visual component  to appear as part of the interface or when certain actions occur.

## Instructions for End User
- You can view the panel that displays the CrimeRecords that have already been added to the CrimeDatabase by opening the application; the main window contains a scrollable list on the right-hand side showing all existing crime records.
- You can generate the first required action related to the story "adding multiple CrimeRecords to a CrimeDatabase" by clicking the “Add Crime Record” button or selecting File -> Add Crime. A form will appear where you can enter type, location, description, and date.
- You can generate the second required action related to the same user story by clicking the “View Unsolved Crimes” button or selecting Filter -> Show Unsolved Crimes. The display panel will update to show only the filtered results.
- You can locate my visual component by looking on the middle of the main window, where an image is displayed. An image is also displayed on the status of the crime after you have created a crime.
- You can save the state of my application by clicking the “Save Database” button or selecting File -> Save from the menu bar.
- You can reload the state of my application by clicking the “Load Database” button or selecting File -> Load from the menu bar. If the file exists, the crime records will be reloaded and displayed in the main panel.

## Phase 4: Task 2
Wed Nov 26 18:38:43 PST 2025
Description is added to Crime: ID 1
Wed Nov 26 18:38:43 PST 2025
Crime added: ID 1 (Theft)
Wed Nov 26 18:38:59 PST 2025
Description is added to Crime: ID 2
Wed Nov 26 18:38:59 PST 2025
Crime added: ID 2 (Homicide)
Wed Nov 26 18:39:02 PST 2025
Crime marked as solved: ID 1
Wed Nov 26 18:39:07 PST 2025
Crime marked as solved: ID 2

## Phase 4 : Task 3
The current design works well for this project, and the UML diagram shows clear relationships between the classes. Each model class has a focused responsibility: CrimeRecord represents a single crime, CrimeDatabase manages the collection of crimes, and logging is handled by Event and EventLog. The GUI interacts with the model but does not handle any of the internal logic, which keeps responsibilities mostly separated.

If I had more time, I would refactor the application by breaking the large CrimeAppGUI class into smaller GUI classes. Right now, the GUI has too many responsibilities in one place, which reduces cohesion and increases coupling inside the class. Separating screens such as the Add Crime View, Search View, and Unsolved Crimes View into their own classes would make each UI component more cohesive and easier to maintain. 
