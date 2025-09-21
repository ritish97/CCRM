package edu.ccrm.cli;

import edu.ccrm.config.AppConfig;
import edu.ccrm.domain.*;
import edu.ccrm.io.*;
import edu.ccrm.service.*;
import edu.ccrm.util.Exceptions;

import java.nio.file.Path;
import java.util.*;

public class MainCLI {
    private static final Scanner sc = new Scanner(System.in);
    private static final StudentService studentService = new StudentService();
    private static final CourseService courseService = new CourseService();
    private static final EnrollmentService enrollmentService = new EnrollmentService();
    private static final ImportExportService io = new ImportExportService();
    private static final BackupService backup = new BackupService();

    public static void main(String[] args) throws Exception {
        AppConfig cfg = AppConfig.getInstance();
        System.out.println("CCRM started. Data folder: " + cfg.getDataFolder());
        try {
            Path studentsCsv = cfg.getDataFolder().resolve("students.csv");
            if (java.nio.file.Files.exists(studentsCsv)) {
                io.importStudentsCsv(studentsCsv);
                System.out.println("Students loaded from " + studentsCsv);
            }
        } catch (Exception e) {
            System.out.println("No existing students.csv found or import failed.");
        }
        boolean running = true;
        while (running) {
            printMenu();
            String choice = sc.nextLine().trim();
            switch (choice) {
                case "1" -> manageStudents();
                case "2" -> manageCourses();
                case "3" -> manageEnrollment();
                case "4" -> importExport();
                case "5" -> doBackup();
                case "6" -> {
                    try {
                        Path studentsCsv = AppConfig.getInstance().getDataFolder().resolve("students.csv");
                        io.exportStudentsCsv(studentsCsv);
                        System.out.println("Students saved to " + studentsCsv);
                    } catch (Exception e) {
                        System.out.println("Failed to save students on exit: " + e.getMessage());
                    }
                    running = false;
                    System.out.println("Exiting...");
                }
                default -> System.out.println("Invalid choice");
            }
        }
    }

    private static void printMenu(){
        System.out.println("\n=== CCRM Menu ===");
        System.out.println("1. Manage Students\n2. Manage Courses\n3. Enrollment & Grades\n4. Import/Export\n5. Backup & Size\n6. Exit");
        System.out.print("Choose: ");
    }

    private static void manageStudents(){
        System.out.println("-- Student management --");
        System.out.print("Add student? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")){
            System.out.print("id: "); String id = sc.nextLine();
            System.out.print("regNo: "); String reg = sc.nextLine();
            System.out.print("name: "); String name = sc.nextLine();
            System.out.print("email: "); String email = sc.nextLine();
            studentService.createStudent(id, reg, name, email);
            System.out.println("Student added.");
        }
        System.out.println("All students:");
        DataStore.getInstance().listStudents().forEach(s-> System.out.println(s.profile()));
    }

    private static void manageCourses(){
        System.out.println("-- Course management --");
        System.out.print("Add course? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")){
            System.out.print("code: "); String code = sc.nextLine();
            System.out.print("title: "); String title = sc.nextLine();
            System.out.print("credits: "); int credits = Integer.parseInt(sc.nextLine());
            System.out.print("instructor name: "); String instr = sc.nextLine();
            Instructor i = new Instructor(UUID.randomUUID().toString(), instr, instr.replaceAll(" ", "@")+"@uni.edu", "Dept");
            System.out.print("semester (SPRING/SUMMER/FALL): "); Semester sem = Semester.valueOf(sc.nextLine().toUpperCase());
            System.out.print("department: "); String dept = sc.nextLine();
            courseService.createCourse(code, title, credits, i, sem, dept);
            System.out.println("Course added.");
        }
        System.out.println("All courses:");
        DataStore.getInstance().listCourses().forEach(c-> System.out.println(c.toString()));
    }

    private static void manageEnrollment(){
        System.out.println("-- Enrollment --");
        System.out.print("Enroll student? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")){
            System.out.print("student id: "); String sid = sc.nextLine();
            System.out.print("course code: "); String cc = sc.nextLine();
            var sOpt = DataStore.getInstance().findStudentById(sid);
            var cOpt = DataStore.getInstance().findCourseByCode(cc.toUpperCase());
            if (sOpt.isPresent() && cOpt.isPresent()){
                try { enrollmentService.enroll(sOpt.get(), cOpt.get()); System.out.println("Enrolled."); }
                catch (Exceptions.MaxCreditLimitExceededException ex) { System.out.println("Cannot enroll: " + ex.getMessage()); }
            } else System.out.println("Student or Course not found.");
        }
        System.out.print("Record marks? (y/n): ");
        if (sc.nextLine().equalsIgnoreCase("y")){
            System.out.print("student id: "); String sid = sc.nextLine();
            System.out.print("course code: "); String cc = sc.nextLine();
            System.out.print("marks (0-100): "); double m = Double.parseDouble(sc.nextLine());
            var sOpt = DataStore.getInstance().findStudentById(sid);
            if (sOpt.isPresent()) enrollmentService.recordMarks(sOpt.get(), cc.toUpperCase(), m);
            System.out.println("Done.");
        }
    }

    private static void importExport(){
        System.out.println("-- Import/Export --");
        try{
            Path studentsCsv = AppConfig.getInstance().getDataFolder().resolve("students.csv");
            System.out.println("Exporting students to " + studentsCsv);
            io.exportStudentsCsv(studentsCsv);
        }catch(Exception e){ e.printStackTrace(); }
    }

    private static void doBackup(){
        System.out.println("-- Backup --");
        try{
            Path source = AppConfig.getInstance().getDataFolder();
            var dest = backup.backup(source);
            System.out.println("Backup created at: " + dest);
            System.out.println("Size (bytes): " + backup.recursiveSize(dest));
        }catch(Exception e){ e.printStackTrace(); }
    }
}
