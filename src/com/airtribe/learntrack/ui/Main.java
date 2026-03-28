package com.airtribe.learntrack.ui;

import java.util.Scanner;
import com.airtribe.learntrack.entity.*;
import com.airtribe.learntrack.service.*;
import com.airtribe.learntrack.util.IdGenerator;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        StudentService studentService = new StudentService();
        CourseService courseService = new CourseService();
        EnrollmentService enrollmentService = new EnrollmentService();

        while (true) {
            System.out.println("\n1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Add Course");
            System.out.println("4. View Courses");
            System.out.println("5. Enroll Student");
            System.out.println("6. View Enrollments");
            System.out.println("7. Exit");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter First Name: ");
                    String fname = sc.next();
                    Student s = new Student(IdGenerator.getStudentId(), fname, "", "", "Batch1");
                    studentService.addStudent(s);
                    break;

                case 2:
                    studentService.listStudents();
                    break;

                case 3:
                    System.out.print("Enter Course Name: ");
                    String cname = sc.next();
                    Course c = new Course(IdGenerator.getCourseId(), cname, "desc", 4);
                    courseService.addCourse(c);
                    break;

                case 4:
                    courseService.listCourses();
                    break;

                case 5:
                    System.out.print("Student ID: ");
                    int sid = sc.nextInt();
                    System.out.print("Course ID: ");
                    int cid = sc.nextInt();
                    Enrollment e = new Enrollment(IdGenerator.getEnrollmentId(), sid, cid);
                    enrollmentService.enroll(e);
                    break;

                case 6:
                    enrollmentService.listEnrollments();
                    break;

                case 7:
                    System.exit(0);
            }
        }
    }
}