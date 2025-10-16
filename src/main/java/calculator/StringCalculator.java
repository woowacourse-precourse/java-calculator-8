package calculator;

/**
 * 문자열 계산기 기능을 제공하는 클래스.
 */
public class StringCalculator {
    /**
     * 입력 문자열을 구분자로 분리하여 숫자 배열을 반환한다.
     *
     * @param input 입력 문자열
     * @param delimiter 숫자를 분리할 구분자
     * @return 분리된 숫자 문자열 배열
     */
    public static String[] splitNumbers(String input, String delimiter) {
        String numbersOnly = removeCustomDelimiterPrefix(input);
        return numbersOnly.split(delimiter);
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
            int numbersStartIndex = input.indexOf("\n") + 1;
            return input.substring(numbersStartIndex);
        }
        return input;
    }
}
