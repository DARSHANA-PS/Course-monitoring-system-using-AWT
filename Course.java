public class Course {
    private int courseId;
    private String courseCode;
    private String courseName;
    private int credits;
    private String instructorName;
    
    public Course() {}
    
    public Course(String courseCode, String courseName, int credits, String instructorName) {
        this.courseCode = courseCode;
        this.courseName = courseName;
        this.credits = credits;
        this.instructorName = instructorName;
    }
    
    // Add getters and setters
    public int getCourseId() { return courseId; }
    public void setCourseId(int courseId) { this.courseId = courseId; }
    
    public String getCourseCode() { return courseCode; }
    public void setCourseCode(String courseCode) { this.courseCode = courseCode; }
    
    public String getCourseName() { return courseName; }
    public void setCourseName(String courseName) { this.courseName = courseName; }
    
    public int getCredits() { return credits; }
    public void setCredits(int credits) { this.credits = credits; }
    
    public String getInstructorName() { return instructorName; }
    public void setInstructorName(String instructorName) { this.instructorName = instructorName; }
}
