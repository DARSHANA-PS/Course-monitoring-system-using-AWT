import java.util.ArrayList;

public class DataStore {
    private static ArrayList<Student> students = new ArrayList<>();
    private static ArrayList<Course> courses = new ArrayList<>();
    
    static {
        // Add some default courses
        courses.add(new Course("CS101", "Java Programming", "3", "Computer Science", "Dr. Smith"));
        courses.add(new Course("CS102", "Database Systems", "3", "Computer Science", "Dr. Johnson"));
        courses.add(new Course("CS103", "Web Development", "3", "Computer Science", "Dr. Williams"));
        courses.add(new Course("MATH101", "Calculus I", "4", "Mathematics", "Dr. Brown"));
        courses.add(new Course("ENG101", "English Composition", "3", "English", "Dr. Davis"));
    }
    
    public static boolean addStudent(Student student) {
        for (Student s : students) {
            if (s.getUsername().equals(student.getUsername())) {
                return false;
            }
        }
        students.add(student);
        return true;
    }
    
    public static boolean validateStudent(String username, String password) {
        for (Student s : students) {
            if (s.getUsername().equals(username) && s.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }
    
    public static Student getStudent(String username) {
        for (Student s : students) {
            if (s.getUsername().equals(username)) {
                return s;
            }
        }
        return null;
    }
    
    public static ArrayList<Student> getAllStudents() {
        return students;
    }
    
    public static void addCourse(Course course) {
        courses.add(course);
    }
    
    public static ArrayList<Course> getAllCourses() {
        return courses;
    }
    
    public static void removeCourse(int index) {
        if (index >= 0 && index < courses.size()) {
            courses.remove(index);
        }
    }
    
    public static int getStudentCount() {
        return students.size();
    }
    
    public static int getCourseCount() {
        return courses.size();
    }
}

// Student class
class Student {
    private String username, password, fullName, email, studentId;
    
    public Student(String username, String password, String fullName, String email, String studentId) {
        this.username = username;
        this.password = password;
        this.fullName = fullName;
        this.email = email;
        this.studentId = studentId;
    }
    
    // Getters
    public String getUsername() { return username; }
    public String getPassword() { return password; }
    public String getFullName() { return fullName; }
    public String getEmail() { return email; }
    public String getStudentId() { return studentId; }
}

// Course class
class Course {
    private String code, name, credits, department, instructor;
    
    public Course(String code, String name, String credits, String department, String instructor) {
        this.code = code;
        this.name = name;
        this.credits = credits;
        this.department = department;
        this.instructor = instructor;
    }
    
    // Getters
    public String getCode() { return code; }
    public String getName() { return name; }
    public String getCredits() { return credits; }
    public String getDepartment() { return department; }
    public String getInstructor() { return instructor; }
}
