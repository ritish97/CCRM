package edu.ccrm.domain;

import java.time.LocalDate;
import java.util.*;

public class Student extends Person {
    private String regNo;
    private boolean active;
    private final Map<String, Enrollment> enrolledCourses = new HashMap<>();
    private LocalDate dateOfRegistration;

    public Student(String id, String regNo, String fullName, String email) {
        super(id, fullName, email);
        this.regNo = regNo;
        this.active = true;
        this.dateOfRegistration = LocalDate.now();
    }

    public String getRegNo() { return regNo; }
    public void setRegNo(String regNo) { this.regNo = regNo; }
    public boolean isActive() { return active; }
    public void deactivate() { this.active = false; }

    public void enroll(Enrollment e) { enrolledCourses.put(e.getCourse().getCode().toString(), e); }
    public void unenroll(String courseCode) { enrolledCourses.remove(courseCode); }

    public Collection<Enrollment> getEnrollments() { return enrolledCourses.values(); }

    @Override
    public String profile() {
        return String.format("Student: %s, RegNo: %s, Email: %s, Active: %s", fullName, regNo, email, active);
    }

    public String transcript() {
        StringBuilder sb = new StringBuilder();
        sb.append("Transcript for ").append(fullName).append("\n");
        double totalPoints = 0; double totalCredits = 0;
        for (Enrollment e : enrolledCourses.values()) {
            sb.append(e.toString()).append("\n");
            totalPoints += e.getGrade().getGradePoint() * e.getCourse().getCredits();
            totalCredits += e.getCourse().getCredits();
        }
        double gpa = totalCredits == 0 ? 0.0 : totalPoints / totalCredits;
        sb.append(String.format("GPA: %.2f", gpa));
        return sb.toString();
    }
}
