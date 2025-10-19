package calculator.validation;

import java.util.List;

public class Validator {

    public static boolean isNullOrBlank(String input) {
        return input == null || input.isBlank();
    }

    // 문자열이 숫자인지 판별
    public static boolean isNumeric(String s) {
        return s.matches("\\d+");
    }

    // 숫자, 양수 판별 -> 아닐 시 예외
    public static void validatePositiveNumber(String s, String input) {
        if (!isNumeric(s) || !s.matches("[1-9]\\d*")) { // 음수 및 001 같은 잘못된 숫자를 판별
            validateCustomDelimiterFormat(s, input); // 커스텀 구분자 형식을 시도 했을 시 (예외 문자를 다르게 하기 위해)
            exception(inputFormat(s) + " => 양수인 숫자를 입력해주세요. (공백 X)");
        }
    }

    // 커스텀 구분자 형식: 문자열 앞부분의 "//"와 "\n" 사이에 위치
    public static boolean isCustomDelimiterFormat(String input) {
        return input.startsWith("//") && input.startsWith("\\n", 3);
    }

    // 커스텀 구분자 지정하려다 실패한 경우 -> 예외처리
    private static void validateCustomDelimiterFormat(String s, String input) {
        if (s.startsWith("//") || s.contains("\\n")) {
            exception(inputFormat(input) + " = 올바른 커스텀 구분자 형식 -> //;\\n");
        }
    }

    public static void isEmpty(List<Integer> list) {
        if (list.isEmpty()) {
            exception("구분자를 숫자와 함께 입력해주세요");
        }
    }

    public static void exception(String s) {
        throw new IllegalArgumentException(s);
    }


    public static String inputFormat(String input) {
        return "\"" + input + "\"";
    }
}
