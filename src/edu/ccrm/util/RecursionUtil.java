package edu.ccrm.util;

import java.nio.file.*;
import java.io.IOException;

public class RecursionUtil {
    public static long folderSizeRecursive(Path p) throws IOException{
        if (!Files.exists(p)) return 0L;
        if (!Files.isDirectory(p)) return Files.size(p);
        long total = 0;
        try (var stream = Files.newDirectoryStream(p)){
            for (Path child : stream){ total += folderSizeRecursive(child); }
        }
        return total;
    }
}
