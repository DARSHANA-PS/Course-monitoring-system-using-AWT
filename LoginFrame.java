import javax.swing.*;
import java.awt.*;

public class LoginFrame extends JFrame {
    private JTextField txtUsername;
    private JPasswordField txtPassword;
    private JComboBox<String> cmbUserType;
    
    public LoginFrame() {
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Course Management System - Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(null);
        getContentPane().setBackground(new Color(240, 248, 255));
        
        JLabel lblTitle = new JLabel("Course Management System", JLabel.CENTER);
        lblTitle.setFont(new Font("Arial", Font.BOLD, 24));
        lblTitle.setForeground(new Color(0, 102, 204));
        lblTitle.setBounds(50, 20, 400, 40);
        add(lblTitle);
        
        JLabel lblUsername = new JLabel("Username:");
        lblUsername.setBounds(100, 80, 100, 30);
        add(lblUsername);
        
        txtUsername = new JTextField();
        txtUsername.setBounds(200, 80, 150, 30);
        add(txtUsername);
        
        JLabel lblPassword = new JLabel("Password:");
        lblPassword.setBounds(100, 120, 100, 30);
        add(lblPassword);
        
        txtPassword = new JPasswordField();
        txtPassword.setBounds(200, 120, 150, 30);
        add(txtPassword);
        
        JLabel lblUserType = new JLabel("User Type:");
        lblUserType.setBounds(100, 160, 100, 30);
        add(lblUserType);
        
        cmbUserType = new JComboBox<>(new String[]{"Student", "Admin"});
        cmbUserType.setBounds(200, 160, 150, 30);
        add(cmbUserType);
        
        JButton btnLogin = new JButton("Login");
        btnLogin.setBounds(120, 210, 100, 35);
        btnLogin.setBackground(new Color(0, 153, 76));
        btnLogin.setForeground(Color.WHITE);
        btnLogin.setFont(new Font("Arial", Font.BOLD, 14));
        btnLogin.addActionListener(e -> performLogin());
        add(btnLogin);
        
        JButton btnSignUp = new JButton("Sign Up");
        btnSignUp.setBounds(250, 210, 100, 35);
        btnSignUp.setBackground(new Color(0, 102, 204));
        btnSignUp.setForeground(Color.WHITE);
        btnSignUp.setFont(new Font("Arial", Font.BOLD, 14));
        btnSignUp.addActionListener(e -> {
            new SignUpFrame().setVisible(true);
            dispose();
        });
        add(btnSignUp);
        
        setSize(500, 320);
        setLocationRelativeTo(null);
        setResizable(false);
    }
    
    private void performLogin() {
        String username = txtUsername.getText();
        String password = new String(txtPassword.getPassword());
        String userType = cmbUserType.getSelectedItem().toString();
        
        // Admin hardcoded login
        if (username.equals("admin") && password.equals("admin123") && userType.equals("Admin")) {
            JOptionPane.showMessageDialog(this, "Login successful! Welcome Admin!");
            new AdminDashboard().setVisible(true);
            this.dispose();
        } 
        // Check student login from DataStore
        else if (userType.equals("Student") && DataStore.validateStudent(username, password)) {
            JOptionPane.showMessageDialog(this, "Login successful! Welcome " + username + "!");
            new StudentDashboard(username).setVisible(true);
            this.dispose();
        } else {
            JOptionPane.showMessageDialog(this, "Invalid credentials!", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    public static void main(String[] args) {
        new LoginFrame().setVisible(true);
    }
}
