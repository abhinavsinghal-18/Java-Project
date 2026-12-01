import java.util.*;
// Abstract parent class demonstrating abstraction
abstract class Person{
    private int id;
    private String name;

    public Person(int id,String name){
        this.id=id;
        this.name=name;
    }

    public int getId(){
        return id;
    }

    public String getName(){
        return name;
    }

    public abstract void displayDetails();
}

// Student inherits properties from Person
class Student extends Person{
    private Set<String> enrolledCourseIds;

    public Student(int id,String name){
        super(id,name);
        enrolledCourseIds=new LinkedHashSet<>();
    }

    // Checks whether student is already enrolled
    public boolean isEnrolled(String courseId){
        return enrolledCourseIds.contains(courseId);
    }

    // Adds course ID to enrollment list
    public void enroll(String courseId){
        enrolledCourseIds.add(courseId);
    }

    // Removes course ID from enrollment list
    public void drop(String courseId){
        enrolledCourseIds.remove(courseId);
    }

    // Returns enrolled courses without allowing external modification
    public Set<String> getEnrolledCourseIds(){
        return Collections.unmodifiableSet(enrolledCourseIds);
    }

    // Method overriding demonstrating polymorphism
    @Override
    public void displayDetails(){
        System.out.println("Student ID: "+getId());
        System.out.println("Student Name: "+getName());
        System.out.println("Enrolled Courses: "+enrolledCourseIds.size());
    }
}

// Course class stores course information
class Course{
    private String courseId;
    private String courseName;
    private int credits;

    public Course(String courseId,String courseName,int credits){
        this.courseId=courseId;
        this.courseName=courseName;
        this.credits=credits;
    }

    public String getCourseId(){
        return courseId;
    }

    public String getCourseName(){
        return courseName;
    }

    public int getCredits(){
        return credits;
    }

    // Displays course code, name and credits
    public void displayCourse(){
        System.out.println("Course Code: "+courseId);
        System.out.println("Course Name: "+courseName);
        System.out.println("Credits: "+credits);
    }
}

// Interface defining enrollment operations
interface EnrollmentService{
    void enrollCourse(int studentId,String courseId)throws EnrollmentException;
    void dropCourse(int studentId,String courseId)throws EnrollmentException;
    void viewRegisteredCourses(int studentId)throws EnrollmentException;
}

// Custom exception for application errors
class EnrollmentException extends Exception{
    public EnrollmentException(String message){
        super(message);
    }
}

// Manages students, courses and enrollment operations
class CourseEnrollmentManager implements EnrollmentService{
    private Map<Integer,Student> students;
    private Map<String,Course> courses;

    public CourseEnrollmentManager(){
        students=new HashMap<>();
        courses=new HashMap<>();
    }

    // Adds a new student
    public void addStudent(int id,String name)throws EnrollmentException{
        if(id<=0||name.trim().isEmpty()){
            throw new EnrollmentException("Invalid student details!");
        }

        if(students.containsKey(id)){
            throw new EnrollmentException("Student ID already exists!");
        }

        students.put(id,new Student(id,name));
        System.out.println("Student added successfully!");
    }

    // Adds a new course with alphanumeric course ID
    public void addCourse(String id,String name,int credits)throws EnrollmentException{
        id=id.trim().toUpperCase();

        if(id.isEmpty()||!id.matches("[A-Z]{2,5}[0-9]{2,5}")||name.trim().isEmpty()||credits<=0){
            throw new EnrollmentException("Invalid course details! Use IDs like CSB201 or CSE311.");
        }

        if(courses.containsKey(id)){
            throw new EnrollmentException("Course ID already exists!");
        }

        courses.put(id,new Course(id,name,credits));
        System.out.println("Course added successfully!");
    }

    // Finds student using student ID
    private Student findStudent(int studentId)throws EnrollmentException{
        Student student=students.get(studentId);

        if(student==null){
            throw new EnrollmentException("Student not found!");
        }

        return student;
    }

    // Finds course using alphanumeric course ID
    private Course findCourse(String courseId)throws EnrollmentException{
        courseId=courseId.trim().toUpperCase();
        Course course=courses.get(courseId);

        if(course==null){
            throw new EnrollmentException("Course not found!");
        }

        return course;
    }

    // Displays all registered students
    public void displayStudents(){
        if(students.isEmpty()){
            System.out.println("No students registered.");
            return;
        }

        System.out.println("\n===== STUDENT LIST =====");

        for(Student student:students.values()){
            student.displayDetails();
            System.out.println("----------------------");
        }
    }

    // Displays all available courses
    public void displayCourses(){
        if(courses.isEmpty()){
            System.out.println("No courses available.");
            return;
        }

        System.out.println("\n===== AVAILABLE COURSES =====");

        for(Course course:courses.values()){
            course.displayCourse();
            System.out.println("----------------------");
        }
    }

    // Enrolls a student in a course
    @Override
    public void enrollCourse(int studentId,String courseId)throws EnrollmentException{
        Student student=findStudent(studentId);
        Course course=findCourse(courseId);

        if(student.isEnrolled(course.getCourseId())){
            throw new EnrollmentException("Student is already enrolled in this course!");
        }

        student.enroll(course.getCourseId());

        System.out.println("Successfully enrolled in "+course.getCourseId()+" - "+course.getCourseName());
    }

    // Drops a course from student's enrollment list
    @Override
    public void dropCourse(int studentId,String courseId)throws EnrollmentException{
        Student student=findStudent(studentId);
        Course course=findCourse(courseId);

        if(!student.isEnrolled(course.getCourseId())){
            throw new EnrollmentException("Student is not enrolled in this course!");
        }

        student.drop(course.getCourseId());

        System.out.println("Successfully dropped "+course.getCourseId()+" - "+course.getCourseName());
    }

    // Displays all courses registered by a student
    @Override
    public void viewRegisteredCourses(int studentId)throws EnrollmentException{
        Student student=findStudent(studentId);

        System.out.println("\nRegistered Courses for "+student.getName());

        if(student.getEnrolledCourseIds().isEmpty()){
            System.out.println("No courses registered.");
            return;
        }

        for(String courseId:student.getEnrolledCourseIds()){
            Course course=courses.get(courseId);

            if(course!=null){
                System.out.println("Course Code: "+course.getCourseId()
                +" | Course Name: "+course.getCourseName()
                +" | Credits: "+course.getCredits());
            }
        }
    }
}

// Main class handles user interaction and menu
public class Main{
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        CourseEnrollmentManager manager=new CourseEnrollmentManager();
        int choice=0;

        // Menu repeats until user selects Exit
        do{
            System.out.println("\n===== COURSE ENROLLMENT PORTAL =====");
            System.out.println("1. Add Student");
            System.out.println("2. Add Course");
            System.out.println("3. View All Students");
            System.out.println("4. View All Courses");
            System.out.println("5. Enroll in Course");
            System.out.println("6. Drop Course");
            System.out.println("7. View Registered Courses");
            System.out.println("8. Exit");

            System.out.print("Enter your choice: ");

            try{
                choice=Integer.parseInt(sc.nextLine().trim());

                switch(choice){
                    case 1:
                        System.out.print("Enter Student ID: ");
                        int studentId=Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Enter Student Name: ");
                        String studentName=sc.nextLine().trim();

                        manager.addStudent(studentId,studentName);
                        break;

                    case 2:
                        // Course ID is read as String, not Integer
                        System.out.print("Enter Course ID (Example: CSB201): ");
                        String courseId=sc.nextLine().trim();

                        System.out.print("Enter Course Name: ");
                        String courseName=sc.nextLine().trim();

                        System.out.print("Enter Credits: ");
                        int credits=Integer.parseInt(sc.nextLine().trim());

                        manager.addCourse(courseId,courseName,credits);
                        break;

                    case 3:
                        manager.displayStudents();
                        break;

                    case 4:
                        manager.displayCourses();
                        break;

                    case 5:
                        System.out.print("Enter Student ID: ");
                        int enrollStudent=Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Enter Course ID: ");
                        String enrollCourse=sc.nextLine().trim();

                        manager.enrollCourse(enrollStudent,enrollCourse);
                        break;

                    case 6:
                        System.out.print("Enter Student ID: ");
                        int dropStudent=Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Enter Course ID: ");
                        String dropCourse=sc.nextLine().trim();

                        manager.dropCourse(dropStudent,dropCourse);
                        break;

                    case 7:
                        System.out.print("Enter Student ID: ");
                        int viewStudent=Integer.parseInt(sc.nextLine().trim());

                        manager.viewRegisteredCourses(viewStudent);
                        break;

                    case 8:
                        System.out.println("Thank you for using the portal!");
                        break;

                    default:
                        System.out.println("Invalid menu choice!");
                }
            }
            catch(NumberFormatException e){
                System.out.println("Please enter a valid numeric value!");
            }
            catch(EnrollmentException e){
                System.out.println("Error: "+e.getMessage());
            }

        }
        while(choice!=8);

        sc.close();
    }
}
