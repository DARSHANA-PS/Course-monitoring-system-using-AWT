import javax.swing.*;
import javax.swing.table.*;
import java.awt.*;

public class StudentDashboard extends JFrame {
    private String username;
    private Student currentStudent;
    
    public StudentDashboard(String username) {
        this.username = username;
        this.currentStudent = DataStore.getStudent(username);
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Student Dashboard - " + currentStudent.getFullName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Header
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(0, 102, 204));
        headerPanel.setPreferredSize(new Dimension(800, 60));
        JLabel lblWelcome = new JLabel("Welcome " + currentStudent.getFullName() + "!");
        lblWelcome.setForeground(Color.WHITE);
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(lblWelcome);
        add(headerPanel, BorderLayout.NORTH);
        
        // Tabs
        JTabbedPane tabbedPane = new JTabbedPane();
        
        // Available Courses Tab
        JPanel coursesPanel = new JPanel(new BorderLayout());
        DefaultTableModel courseModel = new DefaultTableModel(
            new String[]{"Course Code", "Course Name", "Credits", "Department", "Instructor"}, 0);
        
        for (Course course : DataStore.getAllCourses()) {
            courseModel.addRow(new Object[]{
                course.getCode(),
                course.getName(),
                course.getCredits(),
                course.getDepartment(),
                course.getInstructor()
            });
        }
        
        JTable courseTable = new JTable(courseModel);
        JScrollPane scrollPane = new JScrollPane(courseTable);
        coursesPanel.add(scrollPane);
        
        JPanel enrollPanel = new JPanel();
        JButton btnEnroll = new JButton("Enroll in Selected Course");
        btnEnroll.setBackground(new Color(0, 153, 76));
        btnEnroll.setForeground(Color.WHITE);
        btnEnroll.addActionListener(e -> {
            int selectedRow = courseTable.getSelectedRow();
            if (selectedRow >= 0) {
                String courseName = courseModel.getValueAt(selectedRow, 1).toString();
                JOptionPane.showMessageDialog(this, "Enrolled in: " + courseName);
            }
        });
        enrollPanel.add(btnEnroll);
        coursesPanel.add(enrollPanel, BorderLayout.SOUTH);
        
        tabbedPane.addTab("Available Courses", coursesPanel);
        
        // Profile Tab
        JPanel profilePanel = new JPanel();
        profilePanel.setLayout(new BoxLayout(profilePanel, BoxLayout.Y_AXIS));
        profilePanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        
        profilePanel.add(new JLabel("Student Profile"));
        profilePanel.add(Box.createRigidArea(new Dimension(0, 20)));
        profilePanel.add(new JLabel("Name: " + currentStudent.getFullName()));
        profilePanel.add(new JLabel("Username: " + currentStudent.getUsername()));
        profilePanel.add(new JLabel("Email: " + currentStudent.getEmail()));
        profilePanel.add(new JLabel("Student ID: " + currentStudent.getStudentId()));
        
        tabbedPane.addTab("My Profile", profilePanel);
        
        add(tabbedPane, BorderLayout.CENTER);
        
        // Logout button
        JPanel bottomPanel = new JPanel();
        JButton btnLogout = new JButton("Logout");
        btnLogout.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        bottomPanel.add(btnLogout);
        add(bottomPanel, BorderLayout.SOUTH);
        
        setSize(800, 600);
        setLocationRelativeTo(null);
    }
}
