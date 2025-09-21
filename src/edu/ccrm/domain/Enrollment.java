package edu.ccrm.domain;

import java.time.LocalDate;

public class Enrollment {
    private final Student student;
    private final Course course;
    private final LocalDate enrolledOn;
    private double marks = -1;
    private Grade grade = Grade.F;

    public Enrollment(Student s, Course c) {
        this.student = s; this.course = c; this.enrolledOn = LocalDate.now();
    }

    public Student getStudent(){ return student; }
    public Course getCourse(){ return course; }
    public LocalDate getEnrolledOn(){ return enrolledOn; }

    public void recordMarks(double m){
        this.marks = m;
        this.grade = Grade.fromNumeric(m);
    }

    public Grade getGrade(){ return grade; }

    @Override
    public String toString(){
        return String.format("%s | %s | %s | Marks: %.1f | Grade: %s", student.getRegNo(), course.getCode(), course.getTitle(), marks, grade);
    }
}
