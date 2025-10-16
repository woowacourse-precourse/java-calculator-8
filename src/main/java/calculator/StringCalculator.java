package calculator;

import java.util.ArrayList;
import java.util.List;

/**
 * 문자열 계산기 기능을 제공하는 클래스.
 */
public class StringCalculator {
    /**
     * 입력 문자열을 구분자로 분리하여 숫자 배열을 반환한다.
     *
     * @param input 입력 문자열
     * @param delimiters 숫자를 분리할 구분자 문자열
     * @return 분리된 숫자 문자열 배열
     */
    public static String[] splitNumbers(String input, String delimiters) {
        String numbersOnly = removeCustomDelimiterPrefix(input);
        return splitByDelimiters(numbersOnly, delimiters);
    }

    private static String[] splitByDelimiters(String input, String delimiters) {
        List<String> numbers = new ArrayList<>();
        StringBuilder current = new StringBuilder();

        for (char c : input.toCharArray()) {
            if (delimiters.indexOf(c) != -1) {
                if (current.length() > 0) {
                    numbers.add(current.toString());
                    current = new StringBuilder();
                }
            } else {
                current.append(c);
            }
        }

        if (current.length() > 0) {
            numbers.add(current.toString());
        }

        return numbers.toArray(new String[0]);
    }

    /**
     * 입력 문자열에서 커스텀 구분자 선언부를 제거한다.
     * 커스텀 구분자가 없으면 원본 문자열을 그대로 반환한다.
     *
     * @param input 입력 문자열
     * @return 커스텀 구분자 선언부가 제거된 문자열
     */
    private static String removeCustomDelimiterPrefix(String input) {
        if (input.startsWith("//")) {
            int numbersStartIndex = input.indexOf("\\n") + 2;
            return input.substring(numbersStartIndex);
        }
        return input;
    }
}
