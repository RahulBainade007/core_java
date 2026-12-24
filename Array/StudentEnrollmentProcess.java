package Array;

import java.util.Scanner;

record Course(Integer id, String name, Double fee) {
}

record Offer(String offerText) {
}

record EducationInstitute(Course[] courses, Offer[] offers) {

    public void enrollStudentInCourse(int courseId, String studentName) {

        for (Course c : courses) {

            if (c.id() == courseId) {
                System.out.println(studentName + " enrolled in: " + c.name());
                return;
            }
        }

        System.out.println("Course with ID " + courseId + " not found.");
    }
}

record Student(String name, EducationInstitute institute) {

    public void viewCoursesAndFees() {

        for (Course c : institute.courses()) {

            System.out.println(c.id() + " : " 
                + c.name() + " : " + c.fee());
        }
    }

    public void viewOffers() {

        for (Offer o : institute.offers()) {
            System.out.println(o.offerText());
        }
    }

    public void enrollInCourse(int courseId) {

        institute.enrollStudentInCourse(courseId, name);
    }
}

public class StudentEnrollmentProcess {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Course[] courses = {
            new Course(1, "Java", 35000.0),
            new Course(2, ".Net", 30000.0),
            new Course(3, "Python", 32000.0)
        };

        Offer[] offers = {
            new Offer("Special discount: Get 20% off on all courses!"),
            new Offer("Limited time offer: Enroll in any two courses and get one course free!")
        };

        EducationInstitute institute =
            new EducationInstitute(courses, offers);

        System.out.print("Enter student name: ");
        String name = sc.nextLine();

        Student student = new Student(name, institute);

        student.viewCoursesAndFees();

        student.viewOffers();

        System.out.print("Enter course ID to enroll: ");
        int courseId = sc.nextInt();

        student.enrollInCourse(courseId);

        sc.close();
    }
}