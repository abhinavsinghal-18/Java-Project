
import java.util.*;

class Student extends Person {
    private Set<String> enrolledCourseIds;

    public Student(int id, String name) {
        super(id, name);
        enrolledCourseIds = new LinkedHashSet<>();
    }

    public boolean isEnrolled(String courseId) {
        return enrolledCourseIds.contains(courseId);
    }

    public void enroll(String courseId) {
        enrolledCourseIds.add(courseId);
    }

    public void drop(String courseId) {
        enrolledCourseIds.remove(courseId);
    }

    public Set<String> getEnrolledCourseIds() {
        return Collections.unmodifiableSet(enrolledCourseIds);
    }

    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + getId());
        System.out.println("Student Name: " + getName());
        System.out.println("Enrolled Courses: " + enrolledCourseIds.size());
    }
}

