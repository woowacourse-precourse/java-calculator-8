package calculator.io;

import calculator.parsing.InputMetadata;

import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MetadataExtractor {
    private MetadataExtractor() {}

    private static final Pattern META_PATTERN = Pattern.compile(";meta\\(([^)]+)\\)$");
    private static final Pattern OP_PATTERN = Pattern.compile("op=([+\\-*/])");
    private static final Pattern FORMAT_PATTERN = Pattern.compile("format=([a-zA-Z0-9_-]+)");

    public static InputMetadata extract(String input) {
        String trimmed = input.trim();
        Matcher metaMatcher = META_PATTERN.matcher(trimmed);

        if (!metaMatcher.find()) {
            // 메타데이터 없으면 기본값 반환
            return new InputMetadata("+", "default");
        }

        String metaContent = metaMatcher.group(1);

        String operator = extractValue(metaContent, OP_PATTERN).orElse("+");
        String format = extractValue(metaContent, FORMAT_PATTERN).orElse("default");

        return new InputMetadata(operator, format);
    }


    public static String strip(String input) {
        return input.replaceAll(";meta\\([^)]+\\)$", "").trim();
    }

    private static Optional<String> extractValue(String content, Pattern pattern) {
        Matcher matcher = pattern.matcher(content);
        if (matcher.find()) {
            return Optional.of(matcher.group(1));
        }
        return Optional.empty();
    }

}
