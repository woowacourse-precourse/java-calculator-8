package calculator.domain;

import java.util.ArrayList;
import java.util.List;

public class Delimiters {
    private final List<String> defaultDelimiters = List.of(",", ":");
    private final List<String> customDelimiters = new ArrayList<>();

    public Delimiters(String customDelimiters) {
        validateCustomDelimiters(customDelimiters);
        addCustomDelimiters(customDelimiters);
    }

    private void addCustomDelimiters(String customDelimiters) {
        for (char each : customDelimiters.toCharArray()) {
            this.customDelimiters.add(String.valueOf(each));
        }
    }

    private void validateCustomDelimiters(String customDelimiters) {
        for (char each : customDelimiters.toCharArray()) {
            if (Character.isLetterOrDigit(each) && !Character.isLetter(each)) {
                throw new IllegalArgumentException("문자가 아닌 숫자는 구분자가 될 수 없습니다");
            }
        }
    }

    public String getDelimitersRegex() {
        StringBuilder result = new StringBuilder();
        result.append("[");

        for (String each : defaultDelimiters) {
            result.append(each);
        }

        for (String each : customDelimiters) {
            result.append(each);
        }

        result.append("]");

        return result.toString();
    }
}
