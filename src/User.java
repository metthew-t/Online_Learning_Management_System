

// Import necessary packages for IO, time, collections, and GUI

import java.io.Serializable;// Enables object serialization for saving/loading state
import java.time.LocalDateTime; // For date/time operations (scheduling lectures, deadlines)
import java.util.ArrayList;// Dynamic arrays for storing collections
import java.util.HashMap;// Key-value pairs for tracking submissions
import javax.swing.*;// GUI components (JFrame, JButton etc.)
import java.io.*;  // File I/O operations (serialization)
import java.util.List;// Interface for List collections
import java.awt.*; // For AWT components. Core GUI classes (Layout managers, events)

// Abstract base class for all users implementing Serializable for object persistence
public abstract class User implements Serializable {
    protected String userId;    // Protected to allow inheritance
    protected String name;
    protected String email;

 // Constructor to initialize user details
    public User(String userId, String name, String email) {
        this.userId = userId;
        this.name = name;
        this.email = email;
    }
 // Abstract method to be implemented by subclasses
    public abstract void displayDetails();

 // Standard getter methods
    public String getUserId() {
        return userId;
    }
    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
}
// Interface defining payment-related methods
interface Payable {
    double amount();
    void makePayment(double amount) throws PaymentException;// Payment processing
}
// Custom exception for payment-related errors
class PaymentException extends Exception {
    public PaymentException(String message) {
        super(message); }
}
// Custom exception for registration errors
class RegistrationException extends Exception {
    public RegistrationException(String message) {
        super(message); }
}
// Custom exception for submission errors
 class SubmissionException extends Exception {
    public SubmissionException(String message) {
        super(message); }
}

// Record for lecture data that we use in lecture class
record Lecture(String title, String content, LocalDateTime scheduledTime) implements Serializable {

    @Override
    public String toString() {
        return title + " (Scheduled: " + scheduledTime + ")";
    }
}
// Class representing quiz with scheduled time and deadline
class Quiz implements Serializable {
    private final String quizTitle;// Immutable title
    private int totalMarks; // Mutable marks
    private final LocalDateTime scheduledTime;// Immutable
    private final LocalDateTime deadline;// Immutable

  // Constructor to initialize quiz properties
    public Quiz(String quizTitle, int totalMarks, LocalDateTime scheduledTime, LocalDateTime deadline) {
        this.quizTitle = quizTitle;
        this.totalMarks = totalMarks;
        this.scheduledTime = scheduledTime;
        this.deadline = deadline;
    }
 // Getter methods
    public String getQuizTitle() {
        return quizTitle; }
    public LocalDateTime getScheduledTime() {
        return scheduledTime; }
    public LocalDateTime getDeadline() {
        return deadline; }

    @Override
    public String toString() {
        return quizTitle + " (Scheduled: " + scheduledTime + ", Deadline: " + deadline + ")";
    }
 // Setter for total marks
    public void setTotalMarks(int totalMarks) {
        this.totalMarks = totalMarks;
    }
}
// Record for assignment data (immutable)
record Assignment(String assignmentTitle, LocalDateTime dueDate) implements Serializable {

    @Override
    public String toString() {
        return assignmentTitle + " (Due: " + dueDate + ")";
    }
}
// Class representing a course with components
class Course implements Serializable {
    private String courseId;
    private final String courseName; // Immutable
    private final Instructor instructor; // Composition
    private final ArrayList<Lecture> lectures; // Course components
    private final ArrayList<Quiz> quizzes;
    private final ArrayList<Assignment> assignments;

 // Constructor to initialize course
    public Course(String courseId, String courseName, Instructor instructor) {
        this.courseId = courseId;
        this.courseName = courseName;
        this.instructor = instructor;
        this.lectures = new ArrayList<>();
        this.quizzes = new ArrayList<>();
        this.assignments = new ArrayList<>();
    }
 // Methods to add components of course
    public void addLecture(Lecture lecture) {
        lectures.add(lecture); }
    public void addQuiz(Quiz quiz) {
        quizzes.add(quiz); }
    public void addAssignment(Assignment assignment) {
        assignments.add(assignment); }
 // Getter methods
    public String getCourseName() {
        return courseName; }
    public Instructor getInstructor() {
        return instructor; }
    public ArrayList<Lecture> getLectures() {
        return lectures; }
    public ArrayList<Quiz> getQuizzes() {
        return quizzes; }
    public ArrayList<Assignment> getAssignments() {
        return assignments; }

    @Override
    public String toString() {
        return courseName + " (Instructor: " + instructor.getName() + ")";
    }
 // Note: Bug in setCourseId - recursive call
    public void setCourseId() {
        setCourseId(null); // This will cause infinite recursion
    }
//setter method
    public void setCourseId(String courseId) {
        this.courseId = courseId;
    }
}
// Instructor class extending User
class Instructor extends User {
    private final ArrayList<Course> coursesTeaching;// Courses taught by instructor

    public Instructor(String userId, String name, String email) {
        super(userId, name, email);
        this.coursesTeaching = new ArrayList<>();
    }
// Method to add course to instructor's list
    public void addCourse(Course course) {
        coursesTeaching.add(course); }
    public ArrayList<Course> getCoursesTeaching() {
        return coursesTeaching; }

    @Override
    public void displayDetails() {
        System.out.println("Instructor ID: " + userId + ", Name: " + name + ", Email: " + email);
    }

    @Override
    public String getEmail() {
        return super.getEmail();
    }
}
// Student class extending User and implementing Payable
class Student extends User implements Payable {
    private final ArrayList<Course> registeredCourses;
    private double balance;// Payment balance

    private  HashMap<String, Boolean> quizSubmissions;
    private  HashMap<String, Boolean> assignmentSubmissions;// Track submissions

    public Student(String userId, String name, String email) {
        super(userId, name, email);
        this.registeredCourses = new ArrayList<>();
        this.balance = 0.0;
        this.quizSubmissions = new HashMap<>();
        this.assignmentSubmissions = new HashMap<>();
    }
 // Register for course with exception handling
    public void registerCourse(Course course) throws RegistrationException {
        if (registeredCourses.contains(course)) {
            throw new RegistrationException("Already registered for course: " + course.getCourseName());
        }
        registeredCourses.add(course);
        System.out.println(name + " registered for " + course.getCourseName());
    }

    @Override
    public double amount() {
        return 0; // Questionable implementation - should likely return balance
    }
 // Process payment with validation
    @Override
    public void makePayment(double amount) throws PaymentException {
        if (amount <= 0) {
            throw new PaymentException("Payment amount must be positive.");
        }
        balance += amount;
        System.out.println("Payment of ETB" + amount + " made by " + name);
    }

// Getter methods
    public double getBalance() {
        return balance; }
    public ArrayList<Course> getRegisteredCourses() {
        return registeredCourses;
        }

 // Submit quiz with deadline check
    public void submitQuiz(Quiz quiz) throws SubmissionException {
        LocalDateTime now = LocalDateTime.now();
        if (now.isAfter(quiz.getDeadline())) {
            throw new SubmissionException("Deadline passed for quiz: " + quiz.getQuizTitle());
        }
        quizSubmissions.put(quiz.getQuizTitle(), true);
        System.out.println(name + " submitted quiz: " + quiz.getQuizTitle());
    }

// Submit assignment with deadline check
    public void submitAssignment(Assignment assignment) throws SubmissionException {
        LocalDateTime now = LocalDateTime.now();
        if (now.isAfter(assignment.dueDate())) {
            throw new SubmissionException("Deadline passed for assignment: " + assignment.assignmentTitle());
        }
        assignmentSubmissions.put(assignment.assignmentTitle(), true);
        System.out.println(name + " submitted assignment: " + assignment.assignmentTitle());
    }

    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + userId + ", Name: " + name + ", Email: " + email);
        System.out.println("Balance: $" + balance);
    }
}
//create Handles file operations for student data
class FileHandler {
 // Save students to file with GUI file chooser
    public static void saveStudentsGUI(List<Student> students, JFrame parent) {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showSaveDialog(parent);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try (ObjectOutputStream oos = new ObjectOutputStream(new BufferedOutputStream(new FileOutputStream(file)))) {
                oos.writeObject(students);
                JOptionPane.showMessageDialog(parent, "Saved to " + file.getAbsolutePath());
            } catch (IOException e) {
                JOptionPane.showMessageDialog(parent, "Save error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
 // Load students from file with GUI file chooser
    @SuppressWarnings("unchecked")
    public static List<Student> loadStudentsGUI(JFrame parent) {
        JFileChooser chooser = new JFileChooser();
        int result = chooser.showOpenDialog(parent);
        if (result == JFileChooser.APPROVE_OPTION) {
            File file = chooser.getSelectedFile();
            try (ObjectInputStream ois = new ObjectInputStream(new BufferedInputStream(new FileInputStream(file)))) {
                List<Student> students = (List<Student>) ois.readObject();
                JOptionPane.showMessageDialog(parent, "Loaded from " + file.getAbsolutePath());
                return students;
            } catch (IOException | ClassNotFoundException e) {
                JOptionPane.showMessageDialog(parent, "Load error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
        return null;
    }
}
// Login GUI window shows
class LoginGUI extends JFrame {
    private final JTextField userField;
    private final JPasswordField passField;

    public LoginGUI() {
        setTitle("LMS Login");
        setSize(400, 150);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel(new GridLayout(4, 3, 5, 5));
        panel.add(new JLabel("Username:"));
        userField = new JTextField();
        panel.add(userField);

        panel.add(new JLabel("Password:"));
        passField = new JPasswordField();
        panel.add(passField);

        JButton loginButton = new JButton("Login");
        panel.add(new JLabel());
        panel.add(loginButton);

        add(panel);

 // Login button action handler
        loginButton.addActionListener(e -> {
            String user = userField.getText();
            String pass = new String(passField.getPassword());
            if (user.equals("admin") && pass.equals("admin000")) {
             // Hardcoded credentials
                JOptionPane.showMessageDialog(this, "Login Successful!");
                dispose();// Close login window
                SwingUtilities.invokeLater(() -> new MainDashboard().setVisible(true)); // Open main window
            } else {
                JOptionPane.showMessageDialog(this, "Invalid credentials", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }
}
// create Main application window
class MainDashboard extends JFrame {
// Data collections
    private final ArrayList<Student> students = new ArrayList<>();
    private final ArrayList<Instructor> instructors = new ArrayList<>();
    private final ArrayList<Course> courses = new ArrayList<>();

    private final JComboBox<String> studentComboBox = new JComboBox<>();
    private final JComboBox<String> courseComboBox = new JComboBox<>();
    private final JButton registerButton = new JButton("Register");

    private final JComboBox<String> paymentStudentComboBox = new JComboBox<>();
    private final JTextField paymentAmountField = new JTextField(10);
    private final JButton payButton = new JButton("Make Payment");

    private final JComboBox<String> contentCourseComboBox = new JComboBox<>();
    private final JTextArea courseContentArea = new JTextArea(10, 50);

    private JComboBox<String> scheduleComboBox = new JComboBox<>();
    private final JButton weeklyScheduleButton = new JButton("Weekly Schedule");

    private final JComboBox<String> quizComboBox = new JComboBox<>();
    private final JButton submitQuizButton = new JButton("Submit Quiz");

    private final JComboBox<String> assignmentComboBox = new JComboBox<>();
    private final JButton submitAssignmentButton = new JButton("Submit Assignment");

    private final JComboBox<String> finalComboBox = new JComboBox<>();
    private final JButton submit_your_answerButton = new JButton("Submit your answer");

    private final JButton saveButton = new JButton("Save Students");
    private final JButton loadButton = new JButton("Load Students");

    private final JTextArea outputArea = new JTextArea(10, 50);

    public MainDashboard() {
        setTitle("WELCOME TO ONLINE LEARNING MANAGEMENT SYSTEM");
        setSize(800, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
 // Numerous UI components
    // Initialization methods
        initData();
        initComponents();
        initListeners();
        refreshAllComboBoxes();
        displayCourseContent();
    }
 // Core functionality methods:
    private void initData() {
    // Sample data initialization (~50 lines)
            // Creates instructors, courses, lectures, quizzes, assignments
        var inst1 = new Instructor("1001", "Dr. Chala Birbirso", "chala@university.edu");
        instructors.add(inst1);
        Course course1 = new Course("CSEg2202", "Intro to Java OOP", inst1);
        course1.addLecture(new Lecture("Java Basics", "Intro content", LocalDateTime.now().plusDays(1)));
        course1.addLecture(new Lecture("interface", "Intro content", LocalDateTime.now().plusDays(1)));
        course1.addLecture(new Lecture("java file", "Intro content", LocalDateTime.now().plusDays(1)));
        course1.addLecture(new Lecture("Java swing and GUI", "Intro content", LocalDateTime.now().plusDays(1)));
        course1.addQuiz(new Quiz("Java Quiz 1", 20, LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3)));
        course1.addQuiz(new Quiz("Java Quiz 2", 20, LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3)));
        course1.addAssignment(new Assignment("Java Assignment 1", LocalDateTime.now().plusDays(5)));
        course1.addAssignment(new Assignment("Java Assignment 3", LocalDateTime.now().plusDays(5)));
        courses.add(course1);
        Instructor inst2 = new Instructor("2001", "Dr.Dan Tola", "Dan@university.edu");
        instructors.add(inst2);
        Course course2 = new Course("ECEg2204", "Intro to signal", inst2);
        course2.addLecture(new Lecture("Basic Signal", "Intro content", LocalDateTime.now().plusDays(1)));
        course2.addLecture(new Lecture("fourier series", "Intro content", LocalDateTime.now().plusDays(1)));
        course2.addLecture(new Lecture("laplace transform", "Intro content", LocalDateTime.now().plusDays(1)));
        course2.addQuiz(new Quiz("signal Quiz 1", 20, LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3)));
        course2.addQuiz(new Quiz("signal Quiz 2", 20, LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3)));
        course2.addAssignment(new Assignment("signal Assignment 1", LocalDateTime.now().plusDays(5)));
         course2.addAssignment(new Assignment("signal Assignment 2", LocalDateTime.now().plusDays(5)));
        courses.add(course2);
        Instructor inst3 = new Instructor("3001", "Dr. Darertu Abdi", "Derertu@university.edu");
        instructors.add(inst3);
        Course course3 = new Course("CSEg2204", "Intro to Database", inst3);
        course3.addLecture(new Lecture(" Basic Database", "Intro content", LocalDateTime.now().plusDays(1)));
        course3.addLecture(new Lecture(" SQL Database", "Intro content", LocalDateTime.now().plusDays(1)));
        course3.addLecture(new Lecture(" Relational database", "Intro content", LocalDateTime.now().plusDays(1)));
        course3.addLecture(new Lecture(" Transaction", "Intro content", LocalDateTime.now().plusDays(1)));
        course3.addQuiz(new Quiz("Database Quiz 1", 20, LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3)));
        course3.addQuiz(new Quiz("Database Quiz 2", 20, LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3)));
        course3.addAssignment(new Assignment("Database Assignment 1", LocalDateTime.now().plusDays(5)));
        course3.addAssignment(new Assignment("Database Assignment 2", LocalDateTime.now().plusDays(5)));
        courses.add(course3);
        Instructor inst4 = new Instructor("4001", "Dr. Balcha Fure", "Balcha@university.edu");
        instructors.add(inst4);
        Course course4 = new Course("CSEg2208", "Intro to Design", inst4);
        course4.addLecture(new Lecture(" Basic Design", "Intro content", LocalDateTime.now().plusDays(1)));
         course4.addLecture(new Lecture(" Analysis of algorithm", "Intro content", LocalDateTime.now().plusDays(1)));
          course4.addLecture(new Lecture(" Sorting", "Intro content", LocalDateTime.now().plusDays(1)));
        course4.addQuiz(new Quiz("Design Quiz 1", 20, LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3)));
         course4.addQuiz(new Quiz("Design Quiz 2", 20, LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3)));
        course4.addAssignment(new Assignment("Design Assignment 1", LocalDateTime.now().plusDays(5)));
         course4.addAssignment(new Assignment("Design Assignment 2", LocalDateTime.now().plusDays(5)));
        courses.add(course4);
        Instructor inst5 = new Instructor("5001", "Dr. Name Gamo", "Name@university.edu");
        instructors.add(inst5);
        Course course5 = new Course("Math2207", "Intro to discrete", inst5);
        course5.addLecture(new Lecture("basic discrete", "Intro content", LocalDateTime.now().plusDays(1)));
        course5.addLecture(new Lecture("counting technique", "Intro content", LocalDateTime.now().plusDays(1)));
        course5.addLecture(new Lecture("Probability", "Intro content", LocalDateTime.now().plusDays(1)));
        course5.addLecture(new Lecture("Recursion", "Intro content", LocalDateTime.now().plusDays(1)));
        course5.addQuiz(new Quiz("discrete Quiz 1", 20, LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3)));
        course5.addAssignment(new Assignment("discrete Assignment 1", LocalDateTime.now().plusDays(5)));
        courses.add(course5);
        Instructor inst6 = new Instructor("6001", "Dr. Abdala lamma", "Abdala@university.edu");
        instructors.add(inst6);
        Course course6= new Course("Math2201", "Intro to linear algebra", inst6);
        course6.addLecture(new Lecture("basic mathematics ", "Intro content", LocalDateTime.now().plusDays(1)));
        course6.addLecture(new Lecture("matrix ", "Intro content", LocalDateTime.now().plusDays(1)));
        course6.addLecture(new Lecture("vector space ", "Intro content", LocalDateTime.now().plusDays(1)));
        course6.addQuiz(new Quiz("linear Quiz 1", 20, LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3)));
        course6.addAssignment(new Assignment("linear Assignment 1", LocalDateTime.now().plusDays(5)));
         course6.addQuiz(new Quiz("linear Quiz 2", 20, LocalDateTime.now().plusDays(2), LocalDateTime.now().plusDays(3)));
                course6.addAssignment(new Assignment("linear Assignment 2", LocalDateTime.now().plusDays(5)));
        courses.add(course6);

    // Adds sample students
        students.add(new Student("S001", "maty Teferi ", "maty@student.edu"));
        students.add(new Student("S002", "Mikias Abera", "mikias@student.edu"));
        students.add(new Student("S003", "Geleta Tamasgen", "geleta@student.edu"));
        students.add(new Student("S004", "Gadisa Solomon", "gadisa@student.edu"));
        students.add(new Student("S005", "Kasu Geramu", "kasu@student.edu"));
        students.add(new Student("S006", "Abinet Beley", "abinet@student.edu"));
        students.add(new Student("S007", "Sifene Mokonon", "sifene@student.edu"));
        students.add(new Student("S008", "Hawi Tedese", "hawi@student.edu"));
    }

    private void initComponents() {
      // UI layout construction (~100 lines)
            // Creates panels, buttons, text areas
            // Uses BorderLayout, FlowLayout, GridLayout
        JPanel topPanel = new JPanel(new GridLayout(2, 1, 10, 10));

        JPanel regPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        regPanel.setBorder(BorderFactory.createTitledBorder("Student Registration"));
        regPanel.add(new JLabel("Student:"));
        regPanel.add(studentComboBox);
        regPanel.add(new JLabel("Course:"));
        regPanel.add(courseComboBox);
        regPanel.add(registerButton);

        JPanel payPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        payPanel.setBorder(BorderFactory.createTitledBorder("Student Payment"));
        payPanel.add(new JLabel("Student:"));
        payPanel.add(paymentStudentComboBox);
        payPanel.add(new JLabel("Amount:"));
        payPanel.add(paymentAmountField);
        payPanel.add(payButton);

        topPanel.add(regPanel);
        topPanel.add(payPanel);

        JPanel centerPanel = new JPanel(new BorderLayout(10, 10));

        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBorder(BorderFactory.createTitledBorder("Course Content"));
        JPanel contentTop = new JPanel(new FlowLayout(FlowLayout.LEFT));
        contentTop.add(new JLabel("Select Course:"));
        contentTop.add(contentCourseComboBox);
        contentPanel.add(contentTop, BorderLayout.NORTH);
        courseContentArea.setEditable(false);
        contentPanel.add(new JScrollPane(courseContentArea), BorderLayout.CENTER);

        JPanel schedulePanel = new JPanel();
        schedulePanel.setLayout(new FlowLayout(FlowLayout.LEFT, 10, 0));
        schedulePanel.add(weeklyScheduleButton);  // Add Weekly Schedule button first
        contentPanel.setLayout(new BorderLayout(5, 5));
        contentPanel.add(contentCourseComboBox, BorderLayout.NORTH);
        contentPanel.add(new JScrollPane(courseContentArea), BorderLayout.CENTER);

// Add the weekly schedule button at the bottom
        contentPanel.add(weeklyScheduleButton, BorderLayout.SOUTH);

        add(contentPanel, BorderLayout.CENTER);

        JPanel submissionPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        submissionPanel.setBorder(BorderFactory.createTitledBorder("Quiz & Assignment Submission"));
        submissionPanel.add(new JLabel("Quiz:"));
        submissionPanel.add(quizComboBox);
        submissionPanel.add(submitQuizButton);
        submissionPanel.add(Box.createHorizontalStrut(20));
        submissionPanel.add(new JLabel("Assignment:"));
        submissionPanel.add(assignmentComboBox);
        submissionPanel.add(submitAssignmentButton);

        centerPanel.add(contentPanel, BorderLayout.CENTER);
        centerPanel.add(submissionPanel, BorderLayout.SOUTH);

        JPanel bottomPanel = new JPanel(new BorderLayout());
        JPanel filePanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        filePanel.add(saveButton);
        filePanel.add(loadButton);
        bottomPanel.add(filePanel, BorderLayout.NORTH);

        outputArea.setEditable(false);
        bottomPanel.add(new JScrollPane(outputArea), BorderLayout.CENTER);

        add(topPanel, BorderLayout.NORTH);
        add(centerPanel, BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }
    private void showWeeklySchedule() {
      // Generates schedule view for selected course
            // Groups items by day of week
        int selectedIndex = contentCourseComboBox.getSelectedIndex();
        if (selectedIndex < 0 || selectedIndex >= courses.size()) {
            JOptionPane.showMessageDialog(this, "Please select a course first.", "No Course Selected", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Course selectedCourse = courses.get(selectedIndex);

        // Prepare a string for the weekly schedule
        StringBuilder schedule = new StringBuilder();
        schedule.append("Weekly Schedule for ").append(selectedCourse.getCourseName()).append(":\n\n");

        // Create a list for each day of the week
        String[] days = {"Monday", "Tuesday", "Wednesday", "Thursday", "Friday", "Saturday", "Sunday"};
        List<StringBuilder> daySchedules = new ArrayList<>();
        for (int i = 0; i < 7; i++) {
            daySchedules.add(new StringBuilder(days[i] + ":\n"));
        }

        // Add lectures, quizzes, assignments to their respective days
        for (Lecture lecture : selectedCourse.getLectures()) {
            int dayOfWeek = lecture.scheduledTime().getDayOfWeek().getValue() % 7; // Java: Monday=1, Sunday=7
            daySchedules.get(dayOfWeek - 1).append("  Lecture: ").append(lecture.title()).append(" at ").append(lecture.scheduledTime().toLocalTime()).append("\n");
        }
        for (Quiz quiz : selectedCourse.getQuizzes()) {
            int dayOfWeek = quiz.getScheduledTime().getDayOfWeek().getValue() % 7;
            daySchedules.get(dayOfWeek - 1).append("  Quiz: ").append(quiz.getQuizTitle()).append(" at ").append(quiz.getScheduledTime().toLocalTime()).append("\n");
        }
        for (Assignment assignment : selectedCourse.getAssignments()) {
            int dayOfWeek = assignment.dueDate().getDayOfWeek().getValue() % 7;
            daySchedules.get(dayOfWeek - 1).append("  Assignment Due: ").append(assignment.assignmentTitle()).append(" at ").append(assignment.dueDate().toLocalTime()).append("\n");
        }

        // Combine all days into the schedule string
        for (StringBuilder day : daySchedules) {
            schedule.append(day).append("\n");
        }

        // Show the schedule in a dashboard
        JTextArea scheduleArea = new JTextArea(schedule.toString(), 15, 40);
        scheduleArea.setEditable(false);
        scheduleArea.setFont(new Font("Monospaced", Font.PLAIN, 12));
        JOptionPane.showMessageDialog(this, new JScrollPane(scheduleArea), "Weekly Schedule", JOptionPane.INFORMATION_MESSAGE);
    }

    private void initListeners() {
        registerButton.addActionListener(e -> registerStudentToCourse());
        payButton.addActionListener(e -> makeStudentPayment());
        contentCourseComboBox.addActionListener(e -> displayCourseContent());
        weeklyScheduleButton.addActionListener(e -> showWeeklySchedule());
        submitQuizButton.addActionListener(e -> submitQuiz());
        submitAssignmentButton.addActionListener(e -> submitAssignment());
        saveButton.addActionListener(e -> FileHandler.saveStudentsGUI(students, this));
        loadButton.addActionListener(e -> {
            var loaded = FileHandler.loadStudentsGUI(this);
            if (loaded != null) {
                students.clear();
                students.addAll(loaded);
                refreshAllComboBoxes();
                outputArea.append("Student data loaded.\n");
            }
        });
    }

    private void refreshAllComboBoxes() {
        studentComboBox.removeAllItems();
        paymentStudentComboBox.removeAllItems();
        for (Student s : students) {
            studentComboBox.addItem(s.getName());
            paymentStudentComboBox.addItem(s.getName());
        }

        courseComboBox.removeAllItems();
        contentCourseComboBox.removeAllItems();
        for (Course c : courses) {
            courseComboBox.addItem(c.getCourseName());
            contentCourseComboBox.addItem(c.getCourseName());
        }
    }

    private void registerStudentToCourse() {
        int sIndex = studentComboBox.getSelectedIndex();
        int cIndex = courseComboBox.getSelectedIndex();
        if (sIndex < 0 || cIndex < 0) {
            JOptionPane.showMessageDialog(this, "Select both student and course.");
            return;
        }
        Student student = students.get(sIndex);
        Course course = courses.get(cIndex);
        try {
            student.registerCourse(course);
            outputArea.append(student.getName() + " registered for " + course.getCourseName() + "\n");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Registration Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void makeStudentPayment() {
        int sIndex = paymentStudentComboBox.getSelectedIndex();
        if (sIndex < 0) {
            JOptionPane.showMessageDialog(this, "Select a student.");
            return;
        }
        Student student = students.get(sIndex);
        String amountStr = paymentAmountField.getText().trim();
        try {
            double amount = Double.parseDouble(amountStr);
            student.makePayment(amount);
            outputArea.append(student.getName() + " made payment of ETB" + amount + "\n");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Enter a valid number.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Payment Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void displayCourseContent() {
        int cIndex = contentCourseComboBox.getSelectedIndex();
        if (cIndex < 0) return;
        Course course = courses.get(cIndex);

        quizComboBox.removeAllItems();
        for (Quiz q : course.getQuizzes()) quizComboBox.addItem(q.getQuizTitle());

        assignmentComboBox.removeAllItems();
        for (Assignment a : course.getAssignments()) assignmentComboBox.addItem(a.assignmentTitle());

        StringBuilder sb = new StringBuilder();
        sb.append("Course: ").append(course.getCourseName()).append("\nInstructor: ").append(course.getInstructor().getName()).append("\n\n");

        sb.append("Lectures:\n");
        for (Lecture lec : course.getLectures()) {
            sb.append(" - ").append(lec.title()).append(" (").append(lec.scheduledTime()).append(")\n");
        }
        sb.append("\nQuizzes:\n");
        for (Quiz quiz : course.getQuizzes()) {
            sb.append(" - ").append(quiz.getQuizTitle()).append(" (Deadline: ").append(quiz.getDeadline()).append(")\n");
        }
        sb.append("\nAssignments:\n");
        for (Assignment a : course.getAssignments()) {
            sb.append(" - ").append(a.assignmentTitle()).append(" (Due: ").append(a.dueDate()).append(")\n");
        }
        courseContentArea.setText(sb.toString());
    }

    private void submitQuiz() {
        int sIndex = studentComboBox.getSelectedIndex();
        int cIndex = contentCourseComboBox.getSelectedIndex();
        int qIndex = quizComboBox.getSelectedIndex();
        if (sIndex < 0 || cIndex < 0 || qIndex < 0) {
            JOptionPane.showMessageDialog(this, "Select student, course, and quiz.");
            return;
        }
        Student student = students.get(sIndex);
        Course course = courses.get(cIndex);
        Quiz quiz = course.getQuizzes().get(qIndex);
        try {
            student.submitQuiz(quiz);
            outputArea.append(student.getName() + " submitted quiz: " + quiz.getQuizTitle() + "\n");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Submission Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void submitAssignment() {
        int sIndex = studentComboBox.getSelectedIndex();
        int cIndex = contentCourseComboBox.getSelectedIndex();
        int aIndex = assignmentComboBox.getSelectedIndex();
        if (sIndex < 0 || cIndex < 0 || aIndex < 0) {
            JOptionPane.showMessageDialog(this, "Select student, course, and assignment.");
            return;
        }
        Student student = students.get(sIndex);
        Course course = courses.get(cIndex);
        Assignment assignment = course.getAssignments().get(aIndex);
        try {
            student.submitAssignment(assignment);
            outputArea.append(student.getName() + " submitted assignment: " + assignment.assignmentTitle() + "\n");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(this, ex.getMessage(), "Submission Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    public JComboBox<String> getScheduleComboBox() {
        return scheduleComboBox;
    }

    public void setScheduleComboBox(JComboBox<String> scheduleComboBox) {
        this.scheduleComboBox = scheduleComboBox;
    }
}
class OnlineLearningManagementSystem {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            LoginGUI login = new LoginGUI();
            login.setVisible(true);
        });
    }
    }
