package com.airtribe.learntrack.service;

import java.util.ArrayList;
import com.airtribe.learntrack.entity.Enrollment;

public class EnrollmentService {
    private ArrayList<Enrollment> enrollments = new ArrayList<>();

    public void enroll(Enrollment e) {
        enrollments.add(e);
    }

    public void listEnrollments() {
        for (Enrollment e : enrollments) {
            System.out.println("Student " + e.getStudentId() + " -> Course " + e.getCourseId());
        }
    }
}