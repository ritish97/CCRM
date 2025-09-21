package edu.ccrm.service;

import edu.ccrm.domain.*;
import java.util.*;

public class DataStore {
    private static DataStore instance;
    private final Map<String, Student> students = new LinkedHashMap<>();
    private final Map<String, Course> courses = new LinkedHashMap<>();

    private DataStore(){}
    public static synchronized DataStore getInstance(){ if(instance==null) instance=new DataStore(); return instance; }

    // student ops
    public void addStudent(Student s){ students.put(s.getId(), s); }
    public Optional<Student> findStudentById(String id){ return Optional.ofNullable(students.get(id)); }
    public Collection<Student> listStudents(){ return students.values(); }

    // course ops
    public void addCourse(Course c){ courses.put(c.getCode().toString(), c); }
    public Optional<Course> findCourseByCode(String code){ return Optional.ofNullable(courses.get(code)); }
    public Collection<Course> listCourses(){ return courses.values(); }
}
