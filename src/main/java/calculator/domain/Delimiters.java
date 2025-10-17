package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Delimiters {
    private final List<String> defaultDelimiters = List.of(",", ":");
    private final List<String> customDelimiters;

    public Delimiters(String customDelimiters) {
        validateCustomDelimiters(customDelimiters);
        this.customDelimiters = addCustomDelimiters(customDelimiters);
    }

    private List<String> addCustomDelimiters(String customDelimiters) {
        List<String> customDelimitersList = new ArrayList<>();
        for (char each : customDelimiters.toCharArray()) {
            customDelimitersList.add(String.valueOf(each));
        }
        return List.copyOf(customDelimitersList);
    }

    private void validateCustomDelimiters(String customDelimiters) {
        for (char each : customDelimiters.toCharArray()) {
            if (Character.isDigit(each)) {
                throw new IllegalArgumentException("문자가 아닌 숫자는 구분자가 될 수 없습니다");
            }
        }
    }

    public String getDelimitersRegex() {
        List<String> allDelimiters = new ArrayList<>(defaultDelimiters);
        allDelimiters.addAll(customDelimiters);

        String joinedDelimiters = String.join("", allDelimiters);

        return "[" + joinedDelimiters + "]";
    }
}
