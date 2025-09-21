package edu.ccrm.io;

import edu.ccrm.config.AppConfig;
import java.io.IOException;
import java.nio.file.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class BackupService {
    private final Path dataFolder = AppConfig.getInstance().getDataFolder();

    public Path backup(Path sourceFolder) throws IOException{
        String ts = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
        Path dest = dataFolder.resolve("backup_" + ts);
        Files.createDirectories(dest);
        Files.walk(sourceFolder).forEach(src -> {
            try{
                Path rel = sourceFolder.relativize(src);
                Path dst = dest.resolve(rel);
                if (Files.isDirectory(src)) Files.createDirectories(dst);
                else Files.copy(src, dst);
            }catch(IOException e){ throw new RuntimeException(e); }
        });
        return dest;
    }

    public long recursiveSize(Path folder) throws IOException{
        try (var stream = Files.walk(folder)){
            return stream.filter(p->!Files.isDirectory(p)).mapToLong(p->{
                try { return Files.size(p); } catch(IOException ex){ return 0L; }
            }).sum();
        }
    }
}
