package edu.ccrm.io;

import edu.ccrm.domain.*;
import edu.ccrm.service.DataStore;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.stream.Stream;

public class ImportExportService {
    private final DataStore ds = DataStore.getInstance();

    public void importStudentsCsv(Path p) throws IOException{
        try (Stream<String> lines = Files.lines(p, StandardCharsets.UTF_8)){
            lines.skip(1).filter(l->!l.isBlank()).forEach(l->{
                String[] parts = l.split(",");
                // CSV: id,regNo,fullName,email
                Student s = new Student(parts[0].trim(), parts[1].trim(), parts[2].trim(), parts[3].trim());
                ds.addStudent(s);
            });
        }
    }

    public void exportStudentsCsv(Path p) throws IOException{
        Files.createDirectories(p.getParent());
        String header = "id,regNo,fullName,email\n";
        StringBuilder sb = new StringBuilder(header);
        ds.listStudents().forEach(s-> sb.append(String.format("%s,%s,%s,%s\n", s.getId(), s.getRegNo(), s.getFullName(), s.getEmail())));
        Files.writeString(p, sb.toString(), StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING);
    }
}
