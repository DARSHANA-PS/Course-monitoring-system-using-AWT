import java.sql.*;

public class StudentDAO {
    
    public boolean createStudent(Student student) {
        String sql = "INSERT INTO students (user_id, student_code, department, semester) VALUES (?, ?, ?, ?)";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, student.getUserId());
            pstmt.setString(2, student.getStudentCode());
            pstmt.setString(3, student.getDepartment());
            pstmt.setInt(4, student.getSemester());
            
            return pstmt.executeUpdate() > 0;
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }
    
    public Student getStudentByUserId(int userId) {
        String sql = "SELECT * FROM students WHERE user_id = ?";
        
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            
            pstmt.setInt(1, userId);
            ResultSet rs = pstmt.executeQuery();
            
            if (rs.next()) {
                Student student = new Student();
                student.setStudentId(rs.getInt("student_id"));
                student.setUserId(rs.getInt("user_id"));
                student.setStudentCode(rs.getString("student_code"));
                student.setDepartment(rs.getString("department"));
                student.setSemester(rs.getInt("semester"));
                return student;
            }
            
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
}
