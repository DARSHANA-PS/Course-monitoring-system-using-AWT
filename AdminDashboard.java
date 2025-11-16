import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;
import java.util.ArrayList;

public class AdminDashboard extends JFrame {
    private DefaultTableModel courseModel;
    private JTable courseTable;
    
    public AdminDashboard() {
        initComponents();
        loadCourses();
    }
    
    private void initComponents() {
        setTitle("Admin Dashboard");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(220, 53, 69));
        headerPanel.setPreferredSize(new Dimension(900, 60));
        JLabel lblWelcome = new JLabel("Admin Dashboard - Course Management System");
        lblWelcome.setForeground(Color.WHITE);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(lblWelcome);
        add(headerPanel, BorderLayout.NORTH);
        
        // Main Panel with Tabs
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Dashboard Tab
        JPanel dashboardPanel = new JPanel(new GridLayout(2, 3, 20, 20));
        dashboardPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        dashboardPanel.add(createCard("Total Students", String.valueOf(DataStore.getStudentCount()), new Color(52, 152, 219)));
        dashboardPanel.add(createCard("Total Courses", String.valueOf(DataStore.getCourseCount()), new Color(46, 204, 113)));
        dashboardPanel.add(createCard("Total Instructors", "20", new Color(155, 89, 182)));
        dashboardPanel.add(createCard("Active Classes", "15", new Color(241, 196, 15)));
        dashboardPanel.add(createCard("Enrollments", "45", new Color(231, 76, 60)));
        dashboardPanel.add(createCard("Departments", "5", new Color(52, 73, 94)));
        tabbedPane.addTab("Dashboard", dashboardPanel);
        
        // Course Management Tab
        JPanel coursePanel = new JPanel(new BorderLayout());
        coursePanel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        
        // Course Table
        String[] columns = {"Course Code", "Course Name", "Credits", "Department", "Instructor"};
        courseModel = new DefaultTableModel(columns, 0);
        courseTable = new JTable(courseModel);
        courseTable.setRowHeight(25);
        JScrollPane scrollPane = new JScrollPane(courseTable);
        coursePanel.add(scrollPane, BorderLayout.CENTER);
        
        // Button Panel
        JPanel buttonPanel = new JPanel();
        JButton btnAddCourse = new JButton("Add Course");
        btnAddCourse.setBackground(new Color(0, 153, 76));
        btnAddCourse.setForeground(Color.WHITE);
        btnAddCourse.addActionListener(e -> showAddCourseDialog());
        
        JButton btnDeleteCourse = new JButton("Delete Course");
        btnDeleteCourse.setBackground(new Color(220, 53, 69));
        btnDeleteCourse.setForeground(Color.WHITE);
        btnDeleteCourse.addActionListener(e -> deleteCourse());
        
        buttonPanel.add(btnAddCourse);
        buttonPanel.add(btnDeleteCourse);
        coursePanel.add(buttonPanel, BorderLayout.SOUTH);
        
        tabbedPane.addTab("Course Management", coursePanel);
        
        // Student List Tab
        JPanel studentPanel = new JPanel(new BorderLayout());
        String[] studentColumns = {"Username", "Full Name", "Email", "Student ID"};
        DefaultTableModel studentModel = new DefaultTableModel(studentColumns, 0);
        JTable studentTable = new JTable(studentModel);
        
        // Load students
        for (Student student : DataStore.getAllStudents()) {
            studentModel.addRow(new Object[]{
                student.getUsername(),
                student.getFullName(),
                student.getEmail(),
                student.getStudentId()
            });
        }
        
        studentPanel.add(new JScrollPane(studentTable), BorderLayout.CENTER);
        tabbedPane.addTab("Student List", studentPanel);
        
        add(tabbedPane, BorderLayout.CENTER);
        
        // Bottom panel
        JPanel bottomPanel = new JPanel();
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        bottomPanel.add(btnLogout);
        add(bottomPanel, BorderLayout.SOUTH);
        
        setSize(900, 600);
        setLocationRelativeTo(null);
    }
    
    private JPanel createCard(String title, String value, Color color) {
        JPanel card = new JPanel(new BorderLayout());
        card.setBackground(color);
        card.setBorder(BorderFactory.createLineBorder(color.darker(), 2));
        
        JLabel lblTitle = new JLabel(title, JLabel.CENTER);
        lblTitle.setForeground(Color.WHITE);
        lblTitle.setFont(new Font("Arial", Font.PLAIN, 16));
        
        JLabel lblValue = new JLabel(value, JLabel.CENTER);
        lblValue.setForeground(Color.WHITE);
        lblValue.setFont(new Font("Arial", Font.BOLD, 32));
        
        card.add(lblTitle, BorderLayout.NORTH);
        card.add(lblValue, BorderLayout.CENTER);
        
        return card;
    }
    
    private void showAddCourseDialog() {
        JDialog dialog = new JDialog(this, "Add New Course", true);
        dialog.setLayout(new GridLayout(6, 2, 10, 10));
        dialog.setSize(400, 300);
        
        JTextField txtCode = new JTextField();
        JTextField txtName = new JTextField();
        JTextField txtCredits = new JTextField();
        JTextField txtDepartment = new JTextField();
        JTextField txtInstructor = new JTextField();
        
        dialog.add(new JLabel("Course Code:"));
        dialog.add(txtCode);
        dialog.add(new JLabel("Course Name:"));
        dialog.add(txtName);
        dialog.add(new JLabel("Credits:"));
        dialog.add(txtCredits);
        dialog.add(new JLabel("Department:"));
        dialog.add(txtDepartment);
        dialog.add(new JLabel("Instructor:"));
        dialog.add(txtInstructor);
        
        JButton btnSave = new JButton("Save");
        btnSave.addActionListener(e -> {
            Course course = new Course(
                txtCode.getText(),
                txtName.getText(),
                txtCredits.getText(),
                txtDepartment.getText(),
                txtInstructor.getText()
            );
            DataStore.addCourse(course);
            loadCourses();
            dialog.dispose();
        });
        
        dialog.add(new JLabel());
        dialog.add(btnSave);
        
        dialog.setLocationRelativeTo(this);
        dialog.setVisible(true);
    }
    
    private void deleteCourse() {
        int selectedRow = courseTable.getSelectedRow();
        if (selectedRow >= 0) {
            courseModel.removeRow(selectedRow);
            DataStore.removeCourse(selectedRow);
        }
    }
    
    private void loadCourses() {
        courseModel.setRowCount(0);
        for (Course course : DataStore.getAllCourses()) {
            courseModel.addRow(new Object[]{
                course.getCode(),
                course.getName(),
                course.getCredits(),
                course.getDepartment(),
                course.getInstructor()
            });
        }
    }
}
