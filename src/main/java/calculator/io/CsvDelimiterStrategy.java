package calculator.io;

import calculator.parsing.InputRecord;
import calculator.parsing.ParseContext;
import calculator.parsing.RegexFactory;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.stream.Collectors;

public class CsvDelimiterStrategy implements DelimiterStrategy {
    @Override
    public boolean hasCustomDelimiter(String input) {
        return input.trim().endsWith(".csv");
    }

    @Override
    public ParseContext parse(String input) {
        String fileName = input.trim();
        String csvContent;

        // 먼저 클래스패스 리소스로 읽기 시도
        csvContent = readFromClasspath(fileName);

        // 클래스패스에서 못 찾으면 파일 시스템에서 읽기 시도
        if (csvContent == null) {
            csvContent = readFromFileSystem(fileName);
        }

        if (csvContent == null) {
            throw new IllegalArgumentException("CSV 파일을 읽을 수 없습니다: " + fileName);
        }

        csvContent = csvContent.replaceAll("\\s+", "");

        return new ParseContext(
                new InputRecord(csvContent),
                RegexFactory.getCustomRegex(",")
        );
    }

    private String readFromClasspath(String fileName) {
        try {
            InputStream inputStream = getClass().getClassLoader().getResourceAsStream(fileName);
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

    private String readFromFileSystem(String fileName) {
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
