package edu.ccrm.service;

import edu.ccrm.domain.*;
import java.util.*;
import java.util.stream.Collectors;

public class CourseService {
    private final DataStore ds = DataStore.getInstance();

    public Course createCourse(String code, String title, int credits, Instructor instr, Semester sem, String dept){
        Course c = new Course.Builder(code).title(title).credits(credits).instructor(instr).semester(sem).department(dept).build();
        ds.addCourse(c);
        return c;
    }

    public List<Course> filterByInstructor(String name){
        return ds.listCourses().stream().filter(c->c.getInstructor()!=null && c.getInstructor().getFullName().equalsIgnoreCase(name)).collect(Collectors.toList());
    }
}
