package edu.ccrm.service;

import edu.ccrm.domain.*;
import edu.ccrm.util.Exceptions;
import java.util.*;

public class EnrollmentService {
    private final DataStore ds = DataStore.getInstance();
    private final int maxCredits = edu.ccrm.config.AppConfig.getInstance().getMaxCreditsPerSemester();

    public Enrollment enroll(Student s, Course c) throws Exceptions.MaxCreditLimitExceededException{
        int currentCredits = s.getEnrollments().stream().mapToInt(e->e.getCourse().getCredits()).sum();
        if (currentCredits + c.getCredits() > maxCredits) throw new Exceptions.MaxCreditLimitExceededException("Max credits exceeded");
        Enrollment e = new Enrollment(s,c);
        s.enroll(e);
        return e;
    }

    public void recordMarks(Student s, String courseCode, double marks){
        s.getEnrollments().stream().filter(e->e.getCourse().getCode().toString().equalsIgnoreCase(courseCode)).findFirst().ifPresent(e->e.recordMarks(marks));
    }
}
