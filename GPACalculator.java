import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;

// Inherits Frame for window and implements ActionListener for button clicks
public class GPACalculator extends Frame implements ActionListener {

    // Dynamic list size to store object type Subject
    ArrayList<Subject> subjects = new ArrayList<>();

    // Labels
    Label subjectLabel;
    Label hoursLabel;
    Label gradeLabel;
    Label resultLabel;

    // TextFields
    TextField subjectField;
    TextField hoursField;

    // Choice - dropdown
    Choice gradeChoice;

    // Buttons
    Button addButton;
    Button deleteButton;
    Button calculateButton;
    Button clearButton;

    // Subjects Table
    Panel rowsPanel;


    // Constructor
    public GPACalculator() {

        super("GPA Calculator");

        setSize(750, 600);
        setLayout(new BorderLayout(15, 15));
        setBackground(new Color(245, 243, 255));


        // Initialize Components:-

        subjectLabel = new Label("Subject Name:");
        hoursLabel = new Label("Credit Hours:");
        gradeLabel = new Label("Grade:");

        // Increase Labels Font
        Font labelFont = new Font("Arial", Font.BOLD, 18);

        subjectLabel.setFont(labelFont);
        hoursLabel.setFont(labelFont);
        gradeLabel.setFont(labelFont);

        // TextFields
        subjectField = new TextField(20);
        hoursField = new TextField(20);

        // Increase TextFields Font
        Font fieldFont = new Font("Arial", Font.PLAIN, 18);

        subjectField.setFont(fieldFont);
        hoursField.setFont(fieldFont);

        // Choice
        gradeChoice = new Choice();

        gradeChoice.add("A");
        gradeChoice.add("B");
        gradeChoice.add("C");
        gradeChoice.add("D");
        gradeChoice.add("F");

        gradeChoice.setFont(fieldFont);


        // Header
        Panel headerPanel = new Panel(new GridLayout(2, 1)); //for title - subtitle

        headerPanel.setBackground(new Color(67, 17, 145));

        Label title = new Label("GPA Calculator", Label.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(Color.WHITE);

        Label subtitle = new Label(
                "Calculate Your Academic Performance",
                Label.CENTER
        );

        subtitle.setFont(new Font("Arial", Font.PLAIN, 14));
        subtitle.setForeground(Color.WHITE);

        headerPanel.add(title);
        headerPanel.add(subtitle);


        // Input Section
        // FlowLayout : label & field left
        Panel inputPanel = new Panel(new GridLayout(3, 1, 5, 5));

        Panel nameRow = new Panel(new FlowLayout(FlowLayout.LEFT, 15, 8));
        nameRow.add(subjectLabel);
        nameRow.add(subjectField);

        Panel hoursRow = new Panel(new FlowLayout(FlowLayout.LEFT, 15, 8));
        hoursRow.add(hoursLabel);
        hoursRow.add(hoursField);

        Panel gradeRow = new Panel(new FlowLayout(FlowLayout.LEFT, 15, 8));
        gradeRow.add(gradeLabel);
        gradeRow.add(gradeChoice);

        inputPanel.add(nameRow);
        inputPanel.add(hoursRow);
        inputPanel.add(gradeRow);


        // Subjects Section
        Panel subjectsPanel = new Panel(new BorderLayout(5, 5));

        subjectsPanel.setBackground(new Color(245, 243, 255));


        // Table Header
        Panel tableHeaderPanel = new Panel(
                new GridLayout(1, 4, 10, 10)
        );

        tableHeaderPanel.setBackground(new Color(237, 233, 254));

        Label subjectTitle = new Label("SUBJECT", Label.CENTER);
        Label hoursTitle = new Label("HOURS", Label.CENTER);
        Label gradeTitle = new Label("GRADE", Label.CENTER);
        Label pointsTitle = new Label("POINTS", Label.CENTER);

        subjectTitle.setFont(new Font("Arial", Font.BOLD, 13));
        hoursTitle.setFont(new Font("Arial", Font.BOLD, 13));
        gradeTitle.setFont(new Font("Arial", Font.BOLD, 13));
        pointsTitle.setFont(new Font("Arial", Font.BOLD, 13));

        tableHeaderPanel.add(subjectTitle);
        tableHeaderPanel.add(hoursTitle);
        tableHeaderPanel.add(gradeTitle);
        tableHeaderPanel.add(pointsTitle);


        // Rows Panel
        rowsPanel = new Panel(new GridBagLayout());
        rowsPanel.setBackground(Color.WHITE);


        // ScrollPane : case of add more of subject
        ScrollPane scrollPane = new ScrollPane();
        scrollPane.add(rowsPanel);

        // Add to Subjects Panel
        subjectsPanel.add(tableHeaderPanel, BorderLayout.NORTH);
        subjectsPanel.add(scrollPane, BorderLayout.CENTER);


        // Buttons
        Panel buttonPanel = new Panel(
                new FlowLayout(FlowLayout.CENTER, 12, 10)
        );

        addButton = new Button("Add Subject");
        deleteButton = new Button("Delete");
        calculateButton = new Button("Calculate GPA");
        clearButton = new Button("Clear All");

        // Button Colors
        addButton.setBackground(new Color(124, 58, 237));
        addButton.setForeground(Color.WHITE);

        deleteButton.setBackground(new Color(209, 32, 32));
        deleteButton.setForeground(Color.WHITE);

        calculateButton.setBackground(new Color(91, 33, 182));
        calculateButton.setForeground(Color.WHITE);

        clearButton.setBackground(new Color(229, 231, 235));

        // Button Font
        Font buttonFont = new Font("Arial", Font.BOLD, 16);

        addButton.setFont(buttonFont);
        deleteButton.setFont(buttonFont);
        calculateButton.setFont(buttonFont);
        clearButton.setFont(buttonFont);

        // Button Sizes
        addButton.setPreferredSize(new Dimension(150, 45));
        deleteButton.setPreferredSize(new Dimension(110, 45));
        calculateButton.setPreferredSize(new Dimension(180, 45));
        clearButton.setPreferredSize(new Dimension(130, 45));

        // Add Buttons
        buttonPanel.add(addButton);
        buttonPanel.add(deleteButton);
        buttonPanel.add(calculateButton);
        buttonPanel.add(clearButton);


        // GPA Result
        resultLabel = new Label(
                "Your GPA: -- / 4.00",
                Label.CENTER
        );

        resultLabel.setFont(new Font("Arial", Font.BOLD, 20));
        resultLabel.setForeground(new Color(91, 33, 182));


        // Bottom Panel
        Panel bottomPanel = new Panel(new GridLayout(2, 1, 5, 5));

        bottomPanel.add(buttonPanel);
        bottomPanel.add(resultLabel);


        // Center Panel
        Panel centerPanel = new Panel(new BorderLayout(10, 15));

        centerPanel.setBackground(new Color(245, 243, 255));

        centerPanel.add(inputPanel, BorderLayout.NORTH);
        centerPanel.add(subjectsPanel, BorderLayout.CENTER);


        // Add Components
        add(headerPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);


        // ActionListener
        addButton.addActionListener(this);
        deleteButton.addActionListener(this);
        calculateButton.addActionListener(this);
        clearButton.addActionListener(this);


        // Close Window  when press (X)
        addWindowListener(new WindowAdapter() {

            public void windowClosing(WindowEvent e) {
             // close window and delete it from RAM
                dispose();
            }
        });

        // window open in center of screen
        setLocationRelativeTo(null);

        // Show the window after all components are ready
        setVisible(true);

    }


    // Handle Button Events
    @Override   // overrides the parent method - prevent mistakes
    public void actionPerformed(ActionEvent e) {

        if (e.getSource() == addButton) {

            addSubject();

        }

        else if (e.getSource() == deleteButton) {

            deleteSubject();

        }

        else if (e.getSource() == calculateButton) {

            calculateGPA();

        }

        else if (e.getSource() == clearButton) {

            clearAll();

        }

    }


    // Add Subject
    public void addSubject() {

        // .trim(); : remove empty spaces from start and end of word
        String name = subjectField.getText().trim();

        String hoursText = hoursField.getText().trim();

        String grade = gradeChoice.getSelectedItem();

       // isEmpty() : if user add only space
        // ignore it neither add empty subject
        if (name.isEmpty() || hoursText.isEmpty()) {

            resultLabel.setText("Please enter all data!");

            return;

        }

        // Convert String to int safely (prevent crash on letters)
        try {

            int hours = Integer.parseInt(hoursText);

            if (hours <= 0) {

                resultLabel.setText(
                        "Hours must be greater than zero!"
                );

                return;

            }


            Subject subject = new Subject(name, hours, grade);

            subjects.add(subject);


            displaySubjects();


            subjectField.setText("");

            hoursField.setText("");

            gradeChoice.select("A");

            resultLabel.setText("Your GPA: -- / 4.00");


        }

        catch (NumberFormatException ex) {

            resultLabel.setText(
                    "Please enter a valid number for hours!"
            );

        }

    }


    // Display Subjects
    //each row need instruction(place-space) make it in gbc
    public void displaySubjects() {

        // Clear old rows before redrawing table
        rowsPanel.removeAll();

        GridBagConstraints gbc = new GridBagConstraints();
         // make rows under each other
        gbc.gridx = 0;
        gbc.weightx = 1;
        // Stretch row to full width of table
        gbc.fill = GridBagConstraints.HORIZONTAL;
        gbc.anchor = GridBagConstraints.NORTH;
        gbc.insets = new Insets(5, 5, 5, 5);

        int row = 0;


        for (Subject s : subjects) {

            Panel subjectRow = new Panel(
                    new GridLayout(1, 4, 10, 5)
            );

            Label name = new Label(
                    s.getName(),
                    Label.CENTER
            );

            Label hours = new Label(
                    String.valueOf(s.getHours()),
                    Label.CENTER
            );

            Label grade = new Label(
                    s.getGrade(),
                    Label.CENTER
            );

            Label points = new Label(
                    String.format("%.1f", s.getPoints()),
                    Label.CENTER
            );


            subjectRow.add(name);
            subjectRow.add(hours);
            subjectRow.add(grade);
            subjectRow.add(points);

           // make each subject in new row under each other
            gbc.gridy = row++;

            rowsPanel.add(subjectRow, gbc);

        }


        // Empty Panel to keep rows at the top
        //add emptyPanel after last subject
        Panel emptyPanel = new Panel();

        gbc.gridy = row;
        gbc.weighty = 1;

        rowsPanel.add(emptyPanel, gbc);

        // Re-calculate layout (during app)
        rowsPanel.validate();

        // Re-draw panel (during app) delete old and draw
        rowsPanel.repaint();

    }


    // Delete Subject
    public void deleteSubject() {

        String name = subjectField.getText().trim();

        if (name.isEmpty()) {

            resultLabel.setText(
                    "Enter subject name to delete!"
            );

            return;

        }


        boolean found = false;

        for (int i = 0; i < subjects.size(); i++) {
           // Case-insensitive search - delete with ignore upper or small
            if (subjects.get(i).getName().equalsIgnoreCase(name)) {

                //to remove by index delete from ArrayList
                subjects.remove(i);

                found = true;

                break;

            }

        }


        if (found) {

            displaySubjects();

            resultLabel.setText(
                    "Subject deleted successfully!"
            );

            subjectField.setText("");

        }

        else {

            resultLabel.setText("Subject not found!");

        }

    }


    // Calculate GPA
    public void calculateGPA() {

        if (subjects.isEmpty()) {

            resultLabel.setText("No subjects available!");

            return;

        }


        double totalPoints = 0;

        int totalHours = 0;

        // Weighted sum: grade points * credit hours
        for (Subject s : subjects) {

            totalPoints += s.getPoints() * s.getHours();

            totalHours += s.getHours();

        }


        double gpa = totalPoints / totalHours;


        resultLabel.setText(

                "Your GPA: " +
                        String.format("%.2f", gpa) +
                        " / 4.00"

        );

    }


    // Clear All Data
    public void clearAll() {

        subjects.clear();

        subjectField.setText("");

        hoursField.setText("");

        gradeChoice.select("A");

        rowsPanel.removeAll();

        rowsPanel.validate();
        rowsPanel.repaint();

        resultLabel.setText("Your GPA: -- / 4.00");

    }


    // Main Method
    public static void main(String[] args) {

        new GPACalculator();

    }

}