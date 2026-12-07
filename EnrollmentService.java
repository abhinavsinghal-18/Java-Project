
interface EnrollmentService {
    void enrollCourse(int studentId, String courseId)
            throws EnrollmentException;

    void dropCourse(int studentId, String courseId)
            throws EnrollmentException;

    void viewRegisteredCourses(int studentId)
            throws EnrollmentException;
}
