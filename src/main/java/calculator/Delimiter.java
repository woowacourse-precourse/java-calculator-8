package calculator;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Delimiter {
    private Set<String> delimiters = new HashSet<>(List.of(",", ":"));

    private Delimiter() {
    }

    private Delimiter(Set<String> customDelimiter) {
        this.delimiters.addAll(customDelimiter);
    }

    static Delimiter from(String input) {
        Set<String> customDelimiter = parse(input);
        if (customDelimiter.isEmpty()) {
            return new Delimiter();
        }
        return new Delimiter(customDelimiter);
    }

    static private Set<String> parse(String input) {
        Set<String> customDelimiters = new HashSet<>();
        int index = 0;
        while (index + 2 <= input.length() && input.startsWith("//", index)) {
            int endIndex = input.indexOf("\\n", index);
            if (endIndex == -1) {
                throw new IllegalArgumentException("커스텀 구분자 설정 형식이 잘못되었습니다.");
            }
            String customDelimiter = input.substring(index + 2, endIndex);
            if (!isValid(customDelimiter)) {
                throw new IllegalArgumentException("커스텀 구분자를 등록할 수 없는 형식입니다.");
            }
            customDelimiters.add(customDelimiter);
            index = endIndex + 2;
        }
        return customDelimiters;
    }

    static boolean isValid(String delimiter) {
        if (delimiter.isEmpty()) {
            return false;
        }
        if (delimiter.chars().anyMatch(Character::isDigit)) {
            throw new IllegalArgumentException("숫자가 포함된 커스텀 구분자는 등록할 수 없습니다.");
        }
        return true;
    }

    List<String> split(String input) {
        List<String> result = new ArrayList<>();
        StringBuilder token = new StringBuilder();
        List<String> enrollDelimiters = new ArrayList<>(delimiters);
        enrollDelimiters.sort((a, b) -> Integer.compare(b.length(), a.length()));

        for (int i = 0; i < input.length(); ) {
            boolean delimiterFlag = false;
            for (String delimiter : enrollDelimiters) {
                if (input.startsWith(delimiter, i)) {
                    result.add(token.toString());
                    token.setLength(0);
                    i += delimiter.length();
                    delimiterFlag = true;
                    break;
                }
            }
            if (!delimiterFlag) {
                token.append(input.charAt(i));
                i++;
            }
        }
        if (!token.isEmpty()) {
            result.add(token.toString());
        }
        return result;
    }
}
