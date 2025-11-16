public class Student {
    private int studentId;
    private int userId;
    private String studentCode;
    private String department;
    private int semester;
    
    public Student() {}
    
    public Student(int userId, String studentCode, String department, int semester) {
        this.userId = userId;
        this.studentCode = studentCode;
        this.department = department;
        this.semester = semester;
    }
    
    // Getters and Setters
    public int getStudentId() { return studentId; }
    public void setStudentId(int studentId) { this.studentId = studentId; }
    
    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }
    
    public String getStudentCode() { return studentCode; }
    public void setStudentCode(String studentCode) { this.studentCode = studentCode; }
    
    public String getDepartment() { return department; }
    public void setDepartment(String department) { this.department = department; }
    
    public int getSemester() { return semester; }
    public void setSemester(int semester) { this.semester = semester; }
}
