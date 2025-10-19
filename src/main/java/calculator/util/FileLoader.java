package calculator.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Collectors;

public class FileLoader {
    private FileLoader() {
    }

    public static String load(String fileName) {
        // 클래스패스에서 시도
        String content = readFromClasspath(fileName);
        if (content != null) {
            return content;
        }

        // 파일 시스템에서 시도
        content = readFromFileSystem(fileName);
        if (content != null) {
            return content;
        }

        throw new IllegalArgumentException("파일을 읽을 수 없습니다: " + fileName);
    }

    private static String readFromClasspath(String fileName) {
        try (InputStream inputStream = FileLoader.class.getClassLoader().getResourceAsStream(fileName)) {
            if (inputStream == null) {
                return null;
            }

            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(inputStream, StandardCharsets.UTF_8))) {
                return reader.lines().collect(Collectors.joining("\n"));
            }
        } catch (IOException e) {
            return null;
        }
    }

    private static String readFromFileSystem(String fileName) {
        try {
            Path path = Paths.get(fileName);
            if (Files.exists(path)) {
                return Files.readString(path, StandardCharsets.UTF_8);
            }
            return null;
        } catch (IOException e) {
            return null;
        }
    }
}
