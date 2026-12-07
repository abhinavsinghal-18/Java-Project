
import java.util.*;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Creating manager object
        CourseEnrollmentManager manager =
                new CourseEnrollmentManager();

        int choice = 0;

        // Menu repeats until user selects Exit
        do {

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

            try {

                choice = Integer.parseInt(sc.nextLine().trim());

                switch (choice) {

                    case 1:

                        System.out.print("Enter Student ID: ");
                        int studentId =
                                Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Enter Student Name: ");
                        String studentName = sc.nextLine().trim();

                        manager.addStudent(studentId, studentName);
                        break;

                    case 2:

                        System.out.print("Enter Course ID (Example: CSB201): ");
                        String courseId = sc.nextLine().trim();

                        System.out.print("Enter Course Name: ");
                        String courseName = sc.nextLine().trim();

                        System.out.print("Enter Credits: ");
                        int credits =
                                Integer.parseInt(sc.nextLine().trim());

                        manager.addCourse(courseId, courseName, credits);
                        break;

                    case 3:

                        manager.displayStudents();
                        break;

                    case 4:

                        manager.displayCourses();
                        break;

                    case 5:

                        System.out.print("Enter Student ID: ");
                        int enrollStudent =
                                Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Enter Course ID: ");
                        String enrollCourse = sc.nextLine().trim();

                        manager.enrollCourse(enrollStudent, enrollCourse);
                        break;

                    case 6:

                        System.out.print("Enter Student ID: ");
                        int dropStudent =
                                Integer.parseInt(sc.nextLine().trim());

                        System.out.print("Enter Course ID: ");
                        String dropCourse = sc.nextLine().trim();

                        manager.dropCourse(dropStudent, dropCourse);
                        break;

                    case 7:

                        System.out.print("Enter Student ID: ");
                        int viewStudent =
                                Integer.parseInt(sc.nextLine().trim());

                        manager.viewRegisteredCourses(viewStudent);
                        break;

                    case 8:

                        System.out.println(
                            "Thank you for using the portal!"
                        );
                        break;

                    default:

                        System.out.println("Invalid menu choice!");
                }

            }
            catch (NumberFormatException e) {

                System.out.println(
                    "Please enter a valid numeric value!"
                );

            }
            catch (EnrollmentException e) {

                System.out.println("Error: " + e.getMessage());

            }

        } while (choice != 8);

        sc.close();
    }
}
