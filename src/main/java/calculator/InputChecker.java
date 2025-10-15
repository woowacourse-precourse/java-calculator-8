package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class InputChecker {

    ArrayList<Character> separators;
    private final String REGEXP_ONLY_NUM = "^[\\d]*$";
    private final String REGEXP_NUMBERS = "^[0-9]+(\\.[0-9]+)?$";
    private final String REGEXP_IMPOSSIBLE_SEPARATOR = "^[.]";
    private final String REGEXP_CUSTOM_SEPARATOR = "^//(.)\\\\n(.*)";
    String REGEXP_ONLY_SEPARATOR;

    public InputChecker() {
        this.separators = new ArrayList<>(List.of(',', ':'));
    }

    public void makeSeparatorChecker() {
        String result = "[";

        for (Character separator : separators) {
            result = result.concat(separator.toString());
        }

        result += "]";

        REGEXP_ONLY_SEPARATOR = result;
        System.out.println("separator regexp: " + REGEXP_ONLY_SEPARATOR);
    }

    public void printSeparator() {
        System.out.println("separators: " + separators);
    }

    public void addSeparator(Character c) {
        if (isNumber(c.toString())) {
            throw new IllegalArgumentException("숫자는 커스텀 구분자로 사용할 수 없습니다.");
        }

        if (isImpossibleSeparator(c.toString())) {
            throw new IllegalArgumentException(c + "는 커스텀 구분자로 사용할 수 없습니다.");
        }

        separators.add(c);
    }

    public Boolean isSeparator(String s) {
        return Pattern.matches(REGEXP_ONLY_SEPARATOR, s);
    }

    public Boolean isCustomSeparator(String s) {
        return Pattern.matches(REGEXP_CUSTOM_SEPARATOR, s);
    }

    public Boolean isNumber(String s) {
        return Pattern.matches(REGEXP_ONLY_NUM, s);
    }

    public Boolean isImpossibleSeparator(String s) {
        return Pattern.matches(REGEXP_IMPOSSIBLE_SEPARATOR, s);
    }

    public Boolean isValidNumber(String s) {
        return Pattern.matches(REGEXP_NUMBERS, s);
    }
}
