import javax.swing.*;
import java.awt.*;

public class SignUpFrame extends JFrame {
    private JTextField txtUsername, txtFullName, txtEmail, txtStudentId;
    private JPasswordField txtPassword;
    
    public SignUpFrame() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Student Registration");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));
        
        JLabel lblTitle = new JLabel("Student Registration", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 20));
        lblTitle.setForeground(new Color(0, 102, 204));
        lblTitle.setBounds(100, 10, 300, 30);
        add(lblTitle);
        
        // Username
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(50, 60, 100, 30);
        add(lblUsername);
        
        txtUsername = new JTextField();
        txtUsername.setBounds(160, 60, 200, 30);
        add(txtUsername);
        
        // Password
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(50, 100, 100, 30);
        add(lblPassword);
        
        txtPassword = new JPasswordField();
        txtPassword.setBounds(160, 100, 200, 30);
        add(txtPassword);
        
        // Full Name
        JLabel lblFullName = new JLabel("Full Name:");
        lblFullName.setBounds(50, 140, 100, 30);
        add(lblFullName);
        
        txtFullName = new JTextField();
        txtFullName.setBounds(160, 140, 200, 30);
        add(txtFullName);
        
        // Email
        JLabel lblEmail = new JLabel("Email:");
        lblEmail.setBounds(50, 180, 100, 30);
        add(lblEmail);
        
        txtEmail = new JTextField();
        txtEmail.setBounds(160, 180, 200, 30);
        add(txtEmail);
        
        // Student ID
        JLabel lblStudentId = new JLabel("Student ID:");
        lblStudentId.setBounds(50, 220, 100, 30);
        add(lblStudentId);
        
        txtStudentId = new JTextField();
        txtStudentId.setBounds(160, 220, 200, 30);
        add(txtStudentId);
        
        // Register Button
        JButton btnRegister = new JButton("Register");
        btnRegister.setBounds(100, 270, 100, 35);
        btnRegister.setBackground(new Color(0, 153, 76));
        btnRegister.setForeground(Color.WHITE);
        btnRegister.setFont(new Font("Arial", Font.BOLD, 14));
        btnRegister.addActionListener(e -> register());
        add(btnRegister);
        
        // Back Button
        JButton btnBack = new JButton("Back");
        btnBack.setBounds(220, 270, 100, 35);
        btnBack.setBackground(new Color(108, 117, 125));
        btnBack.setForeground(Color.WHITE);
        btnBack.setFont(new Font("Arial", Font.BOLD, 14));
        btnBack.addActionListener(e -> {
            new LoginFrame().setVisible(true);
            dispose();
        });
        add(btnBack);
        
        setSize(450, 350);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    private void register() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());
        String fullName = txtFullName.getText();
        String email = txtEmail.getText();
        String studentId = txtStudentId.getText();
        
        if (username.isEmpty() || password.isEmpty() || fullName.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please fill all required fields!");
            return;
        }
        
        Student student = new Student(username, password, fullName, email, studentId);
        if (DataStore.addStudent(student)) {
            JOptionPane.showMessageDialog(this, "Registration successful! You can now login.");
            new LoginFrame().setVisible(true);
            dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Username already exists!");
        }
    }
}
