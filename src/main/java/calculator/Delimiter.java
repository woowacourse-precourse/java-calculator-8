package calculator;

import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Delimiter {
    private Set<String> delimiters = new HashSet<>(List.of(",", ":"));

    private Delimiter() {
    }

    private Delimiter(String customDelimiter) {
        this.delimiters.add(customDelimiter);
    }

    static Delimiter from(String input) {
        String customDelimiter = parse(input);
        if (customDelimiter == null) {
            new Delimiter();
        }
        return new Delimiter(customDelimiter);
    }

    static private String parse(String input) {
        if (input.startsWith("//")) {
            int endIndex = input.indexOf("\\n");
            if (endIndex == -1) {
                throw new IllegalArgumentException("커스텀 구분자 설정 형식이 잘못되었습니다.");
            }
            String customDelimiter = input.substring(2, endIndex);
            if (!isValid(customDelimiter)) {
                throw new IllegalArgumentException("커스텀 구분자를 등록할 수 없는 형식입니다.");
            }
            return customDelimiter;
        }
        return null;
    }

    static boolean isValid(String delimiter) {
        if (delimiter.isEmpty()) {
            return false;
        }
        Set<String> reservedFormat = new HashSet<>(List.of("//", "\\n"));
        return true;
    }

    Set<String> getDelimiters() {
        return delimiters;
    }
}
