package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
public class StringCalculator {
    private static final String DEFAULT_DELIMITER = ",|:";

    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.+)\n(.*)");
    private StringCalculator() {}
    public static int add(String input) {
        if(input == null || input.isBlank()) {
            return 0;
        }

        String numbers = input;
        String delimiters = DEFAULT_DELIMITER;

        // 1. Custom 구분자 확인 & 예외처리
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(input);
        if(matcher.find()) { // custom 구분자
            delimiters = matcher.group(1);
            numbers = matcher.group(2);

            // 구분자 유효성 검사

        }
        else { // default 구분자

        }
        // 숫자 문자열 유효성 검사
        // 2. 구분자로 문자열 숫자 split
        // 3. 숫자로 변환 후 sum 계산

    }
}
/*
package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {

    // 기본 구분자 (쉼표 또는 콜론)
    private static final String DEFAULT_DELIMITER = ",|:";

    // 커스텀 구분자 패턴 (예: "//;\n1;2;3" -> 그룹 1: 구분자, 그룹 2: 숫자 문자열)
    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\n(.*)");

    /**
     * 입력 문자열에서 숫자를 추출하여 더한 합을 반환합니다.
     * @param text 구분자와 양수로 구성된 문자열
     * @return 덧셈 결과

public int add(String text) {
    // 5. 빈 문자열 입력 시 0 반환
    if (text == null || text.isEmpty()) {
        return 0;
    }

    String delimiter = DEFAULT_DELIMITER;
    String numbers = text;

    // 4. 커스텀 구분자 처리 기능
    Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(text);
    if (matcher.find()) {
        delimiter = matcher.group(1); // 커스텀 구분자
        numbers = matcher.group(2);    // 숫자 문자열

        // [추가 예외 처리] 커스텀 구분자가 숫자로만 이루어진 경우
        if (delimiter.matches("\\d+")) {
            throw new IllegalArgumentException("잘못된 형식: 커스텀 구분자는 숫자를 포함할 수 없습니다.");
        }
    } else if (text.startsWith("//")) {
        // [추가 예외 처리] 커스텀 구분자 형식이 "//"로 시작하지만 "\n"이 없는 등 잘못된 형식인 경우
        throw new IllegalArgumentException("잘못된 형식: 커스텀 구분자 형식이 올바르지 않습니다. (//<구분자>\\n<숫자들> 형식이어야 함)");
    }

    return sum(numbers, delimiter);
}

    // 문자열을 분리하고 합산하는 내부 메소드
    private int sum(String numbers, String delimiter) {
        // 정규 표현식을 사용하여 문자열 분리 (기본 또는 커스텀 구분자)
        String[] tokens = numbers.split(delimiter);

        int sum = 0;
        for (String token : tokens) {
            if (token.isEmpty()) {
                continue; // 분리 결과 빈 문자열(예: "1,")은 무시
            }
            sum += parseAndValidateNumber(token);
        }
        return sum;
    }

    // 숫자로 변환하고 양수/음수를 검증하는 내부 메소드
    private int parseAndValidateNumber(String token) {
        int number;
        try {
            number = Integer.parseInt(token);
        } catch (NumberFormatException e) {
            // [2. 예외 처리] 정해진 구분자 외의 문자(숫자가 아닌 문자)가 입력된 경우
            throw new IllegalArgumentException("잘못된 값 입력: 숫자가 아닌 문자열이 포함됨 (" + token + ")", e);
        }

        // [2. 예외 처리] 음수를 입력할 경우
        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
        }

        // 3. 구분자로 분리된 양수의 합을 계산 (양수만 유효하므로 0 이상의 값만 통과)
        return number;
    }
}
 */