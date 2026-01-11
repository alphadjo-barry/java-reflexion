package org.example.utils;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;

public class ReflectionUtil {

    public static String getNotificationClass(String criteria) throws IOException {

        Path path = Paths.get("src/main/resources/config.txt");
        List<String> lines = Files.readAllLines(path);

        for (String line : lines) {
            if (line.contains(criteria)) {
                return line.split("=", 2)[1];
            }
        }

        return  null;
    }
}
