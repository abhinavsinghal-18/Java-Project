
import java.util.*;

class CourseEnrollmentManager implements EnrollmentService {

    private Map<Integer, Student> students;
    private Map<String, Course> courses;

    public CourseEnrollmentManager() {
        students = new HashMap<>();
        courses = new HashMap<>();
    }

    // Adds a new student
    public void addStudent(int id, String name)
            throws EnrollmentException {

        if (id <= 0 || name.trim().isEmpty()) {
            throw new EnrollmentException("Invalid student details!");
        }

        if (students.containsKey(id)) {
            throw new EnrollmentException("Student ID already exists!");
        }

        students.put(id, new Student(id, name));
        System.out.println("Student added successfully!");
    }

    // Adds a new course
    public void addCourse(String id, String name, int credits)
            throws EnrollmentException {

        id = id.trim().toUpperCase();

        if (id.isEmpty()
                || !id.matches("[A-Z]{2,5}[0-9]{2,5}")
                || name.trim().isEmpty()
                || credits <= 0) {

            throw new EnrollmentException(
                "Invalid course details! Use IDs like CSB201 or CSE311."
            );
        }

        if (courses.containsKey(id)) {
            throw new EnrollmentException("Course ID already exists!");
        }

        courses.put(id, new Course(id, name, credits));
        System.out.println("Course added successfully!");
    }

    // Finds a student
    private Student findStudent(int studentId)
            throws EnrollmentException {

        Student student = students.get(studentId);

        if (student == null) {
            throw new EnrollmentException("Student not found!");
        }

        return student;
    }

    // Finds a course
    private Course findCourse(String courseId)
            throws EnrollmentException {

        courseId = courseId.trim().toUpperCase();

        Course course = courses.get(courseId);

        if (course == null) {
            throw new EnrollmentException("Course not found!");
        }

        return course;
    }

    // Displays all students
    public void displayStudents() {

        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }

        System.out.println("\n===== STUDENT LIST =====");

        for (Student student : students.values()) {
            student.displayDetails();
            System.out.println("----------------------");
        }
    }

    // Displays all courses
    public void displayCourses() {

        if (courses.isEmpty()) {
            System.out.println("No courses available.");
            return;
        }

        System.out.println("\n===== AVAILABLE COURSES =====");

        for (Course course : courses.values()) {
            course.displayCourse();
            System.out.println("----------------------");
        }
    }

    // Enrolls a student
    @Override
    public void enrollCourse(int studentId, String courseId)
            throws EnrollmentException {

        Student student = findStudent(studentId);
        Course course = findCourse(courseId);

        if (student.isEnrolled(course.getCourseId())) {
            throw new EnrollmentException(
                "Student is already enrolled in this course!"
            );
        }

        student.enroll(course.getCourseId());

        System.out.println(
            "Successfully enrolled in "
            + course.getCourseId() + " - "
            + course.getCourseName()
        );
    }

    // Drops a course
    @Override
    public void dropCourse(int studentId, String courseId)
            throws EnrollmentException {

        Student student = findStudent(studentId);
        Course course = findCourse(courseId);

        if (!student.isEnrolled(course.getCourseId())) {
            throw new EnrollmentException(
                "Student is not enrolled in this course!"
            );
        }

        student.drop(course.getCourseId());

        System.out.println(
            "Successfully dropped "
            + course.getCourseId() + " - "
            + course.getCourseName()
        );
    }

    // Views registered courses
    @Override
    public void viewRegisteredCourses(int studentId)
            throws EnrollmentException {

        Student student = findStudent(studentId);

        System.out.println(
            "\nRegistered Courses for " + student.getName()
        );

        if (student.getEnrolledCourseIds().isEmpty()) {
            System.out.println("No courses registered.");
            return;
        }

        for (String courseId : student.getEnrolledCourseIds()) {

            Course course = courses.get(courseId);

            if (course != null) {
                System.out.println(
                    "Course Code: " + course.getCourseId()
                    + " | Course Name: " + course.getCourseName()
                    + " | Credits: " + course.getCredits()
                );
            }
        }
    }
}
