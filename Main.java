import java.util.Scanner;
import java.util.List;

public class Main {
    private static Scanner scanner = new Scanner(System.in);
    private static UserDAO userDAO = new UserDAO();
    private static CourseDAO courseDAO = new CourseDAO();
    private static StudentDAO studentDAO = new StudentDAO();
    private static EnrollmentDAO enrollmentDAO = new EnrollmentDAO();
    private static User currentUser = null;
    private static Student currentStudent = null;
    
    public static void main(String[] args) {
        System.out.println("======================================");
        System.out.println("   COURSE MANAGEMENT SYSTEM");
        System.out.println("======================================");
        
        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else {
                showMainMenu();
            }
        }
    }
    
    // LOGIN MENU
    private static void showLoginMenu() {
        System.out.println("\n--- LOGIN MENU ---");
        System.out.println("1. Login");
        System.out.println("2. Sign Up");
        System.out.println("3. Exit");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline
        
        switch (choice) {
            case 1:
                login();
                break;
            case 2:
                signup();
                break;
            case 3:
                System.out.println("Thank you for using Course Management System!");
                System.exit(0);
                break;
            default:
                System.out.println("Invalid option! Please try again.");
        }
    }
    
    // LOGIN FUNCTION
    private static void login() {
        System.out.println("\n--- LOGIN ---");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        System.out.print("Password: ");
        String password = scanner.nextLine();
        
        currentUser = userDAO.login(username, password);
        
        if (currentUser != null) {
            System.out.println("\n✓ Login successful! Welcome " + currentUser.getFullName());
            
            // If student, load student details
            if (currentUser.getUserType().equals("student")) {
                currentStudent = studentDAO.getStudentByUserId(currentUser.getUserId());
            }
        } else {
            System.out.println("\n✗ Invalid username or password!");
        }
    }
    
    // SIGNUP FUNCTION
    private static void signup() {
        System.out.println("\n--- SIGN UP ---");
        System.out.print("Username: ");
        String username = scanner.nextLine();
        
        // Check if username already exists
        if (userDAO.isUsernameExists(username)) {
            System.out.println("✗ Username already exists!");
            return;
        }
        
        System.out.print("Password: ");
        String password = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Full Name: ");
        String fullName = scanner.nextLine();
        
        System.out.println("User Type:");
        System.out.println("1. Student");
        System.out.println("2. Instructor");
        System.out.println("3. Admin");
        System.out.print("Choose type: ");
        int typeChoice = scanner.nextInt();
        scanner.nextLine();
        
        String userType = "";
        switch (typeChoice) {
            case 1: userType = "student"; break;
            case 2: userType = "instructor"; break;
            case 3: userType = "admin"; break;
            default:
                System.out.println("Invalid choice!");
                return;
        }
        
        User user = new User(username, password, email, fullName, userType);
        
        if (userDAO.signup(user)) {
            System.out.println("\n✓ Registration successful!");
            
            // If student, create student record
            if (userType.equals("student")) {
                System.out.print("Student Code: ");
                String studentCode = scanner.nextLine();
                System.out.print("Department: ");
                String department = scanner.nextLine();
                System.out.print("Semester: ");
                int semester = scanner.nextInt();
                scanner.nextLine();
                
                Student student = new Student(user.getUserId(), studentCode, department, semester);
                studentDAO.createStudent(student);
            }
            
            System.out.println("You can now login with your credentials.");
        } else {
            System.out.println("\n✗ Registration failed! Please try again.");
        }
    }
    
    // MAIN MENU (After Login)
    private static void showMainMenu() {
        System.out.println("\n--- MAIN MENU ---");
        System.out.println("Logged in as: " + currentUser.getFullName() + " (" + currentUser.getUserType() + ")");
        
        if (currentUser.getUserType().equals("admin")) {
            showAdminMenu();
        } else if (currentUser.getUserType().equals("instructor")) {
            showInstructorMenu();
        } else if (currentUser.getUserType().equals("student")) {
            showStudentMenu();
        }
    }
    
    // ADMIN MENU
    private static void showAdminMenu() {
        System.out.println("\n1. Add New Course");
        System.out.println("2. View All Courses");
        System.out.println("3. View All Users");
        System.out.println("4. View All Students");
        System.out.println("5. Logout");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                addCourse();
                break;
            case 2:
                viewAllCourses();
                break;
            case 3:
                viewAllUsers();
                break;
            case 4:
                viewAllStudents();
                break;
            case 5:
                logout();
                break;
        }
    }
    
    // STUDENT MENU
    private static void showStudentMenu() {
        System.out.println("\n1. View Available Courses");
        System.out.println("2. Enroll in Course");
        System.out.println("3. View My Courses");
        System.out.println("4. My Profile");
        System.out.println("5. Logout");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                viewAllCourses();
                break;
            case 2:
                enrollInCourse();
                break;
            case 3:
                viewMyCourses();
                break;
            case 4:
                viewProfile();
                break;
            case 5:
                logout();
                break;
        }
    }
    
    // INSTRUCTOR MENU
    private static void showInstructorMenu() {
        System.out.println("\n1. View All Courses");
        System.out.println("2. View My Courses");
        System.out.println("3. View Students");
        System.out.println("4. Logout");
        System.out.print("Choose option: ");
        
        int choice = scanner.nextInt();
        scanner.nextLine();
        
        switch (choice) {
            case 1:
                viewAllCourses();
                break;
            case 2:
                // View instructor's courses
                break;
            case 3:
                // View students in courses
                break;
            case 4:
                logout();
                break;
        }
    }
    
    // ADD COURSE (Admin)
    private static void addCourse() {
        System.out.println("\n--- ADD NEW COURSE ---");
        System.out.print("Course Code: ");
        String code = scanner.nextLine();
        System.out.print("Course Name: ");
        String name = scanner.nextLine();
        System.out.print("Credits: ");
        int credits = scanner.nextInt();
        scanner.nextLine();
        System.out.print("Instructor Name: ");
        String instructor = scanner.nextLine();
        
        Course course = new Course(code, name, credits, instructor);
        
        if (courseDAO.addCourse(course)) {
            System.out.println("✓ Course added successfully!");
        } else {
            System.out.println("✗ Failed to add course!");
        }
    }
    
    // VIEW ALL COURSES
    private static void viewAllCourses() {
        List<Course> courses = courseDAO.getAllCourses();
        System.out.println("\n--- ALL COURSES ---");
        System.out.println("ID | Code | Name | Credits | Instructor");
        System.out.println("------------------------------------------------");
        for (Course course : courses) {
            System.out.printf("%d | %s | %s | %d | %s%n",
                course.getCourseId(),
                course.getCourseCode(),
                course.getCourseName(),
                course.getCredits(),
                course.getInstructorName());
        }
    }
    
    // ENROLL IN COURSE (Student)
    private static void enrollInCourse() {
        viewAllCourses();
        System.out.print("\nEnter Course ID to enroll: ");
        int courseId = scanner.nextInt();
        scanner.nextLine();
        
        // Check if already enrolled
        if (enrollmentDAO.isStudentEnrolled(currentStudent.getStudentId(), courseId)) {
            System.out.println("✗ You are already enrolled in this course!");
            return;
        }
        
        if (enrollmentDAO.enrollStudent(currentStudent.getStudentId(), courseId)) {
            System.out.println("✓ Successfully enrolled in course!");
        } else {
            System.out.println("✗ Enrollment failed!");
        }
    }
    
    // VIEW MY COURSES (Student)
    private static void viewMyCourses() {
        List<Course> courses = enrollmentDAO.getStudentCourses(currentStudent.getStudentId());
        System.out.println("\n--- MY ENROLLED COURSES ---");
        if (courses.isEmpty()) {
            System.out.println("You haven't enrolled in any courses yet.");
        } else {
            System.out.println("Code | Name | Credits | Instructor");
            System.out.println("----------------------------------------");
            for (Course course : courses) {
                System.out.printf("%s | %s | %d | %s%n",
                    course.getCourseCode(),
                    course.getCourseName(),
                    course.getCredits(),
                    course.getInstructorName());
            }
        }
    }
    
    // VIEW PROFILE
    private static void viewProfile() {
        System.out.println("\n--- MY PROFILE ---");
        System.out.println("Name: " + currentUser.getFullName());
        System.out.println("Username: " + currentUser.getUsername());
        System.out.println("Email: " + currentUser.getEmail());
        System.out.println("Type: " + currentUser.getUserType());
        
        if (currentStudent != null) {
            System.out.println("Student Code: " + currentStudent.getStudentCode());
            System.out.println("Department: " + currentStudent.getDepartment());
            System.out.println("Semester: " + currentStudent.getSemester());
        }
    }
    
    // VIEW ALL USERS (Admin)
    private static void viewAllUsers() {
        List<User> users = userDAO.getAllUsers();
        System.out.println("\n--- ALL USERS ---");
        System.out.println("ID | Username | Full Name | Email | Type");
        System.out.println("------------------------------------------------");
        for (User user : users) {
            System.out.printf("%d | %s | %s | %s | %s%n",
                user.getUserId(),
                user.getUsername(),
                user.getFullName(),
                user.getEmail(),
                user.getUserType());
        }
    }
    
    // VIEW ALL STUDENTS (Admin)
    private static void viewAllStudents() {
        // Implementation for viewing all students
        System.out.println("\n--- ALL STUDENTS ---");
        // Add implementation
    }
    
    // LOGOUT
    private static void logout() {
        currentUser = null;
        currentStudent = null;
        System.out.println("\n✓ Logged out successfully!");
    }
}
