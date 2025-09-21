package edu.ccrm.service;

import edu.ccrm.domain.*;
import java.util.*;
import java.util.stream.Collectors;

public class StudentService {
    private final DataStore ds = DataStore.getInstance();

    public Student createStudent(String id, String regNo, String name, String email){
        Student s = new Student(id, regNo, name, email);
        ds.addStudent(s);
        return s;
    }

    public List<Student> searchByName(String q){
        return ds.listStudents().stream()
            .filter(s -> s.getFullName().toLowerCase().contains(q.toLowerCase()))
            .collect(Collectors.toList());
    }
}
