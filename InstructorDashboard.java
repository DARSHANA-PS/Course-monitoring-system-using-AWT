import javax.swing.*;
import java.awt.*;

public class InstructorDashboard extends JFrame {
    private User currentUser;
    
    public InstructorDashboard(User user) {
        this.currentUser = user;
        initComponents();
    }
    
    private void initComponents() {
        setTitle("Instructor Dashboard - " + currentUser.getFullName());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        
        // Header Panel
        JPanel headerPanel = new JPanel();
        headerPanel.setBackground(new Color(255, 193, 7));
        headerPanel.setPreferredSize(new Dimension(800, 60));
        
        JLabel lblWelcome = new JLabel("Instructor Dashboard - " + currentUser.getFullName());
        lblWelcome.setFont(new Font("Arial", Font.BOLD, 20));
        headerPanel.add(lblWelcome);
        
        add(headerPanel, BorderLayout.NORTH);
        
        // Main content
        JPanel mainPanel = new JPanel();
        mainPanel.add(new JLabel("Instructor features coming soon..."));
        add(mainPanel, BorderLayout.CENTER);
        
        setSize(800, 600);
        setLocationRelativeTo(null);
    }
}
