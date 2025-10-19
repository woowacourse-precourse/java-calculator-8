package calculator;

import java.util.regex.Pattern;

/**
 * 문자열로 입력된 숫자들을 구분자로 분리하여 더하는 계산기
 */
public class Calculator {
    private static final String DEFAULT_DELIMITER = ",|:";

    private static final String CUSTOM_PREFIX = "//";
    private static final String CUSTOM_SUFFIX = "\\n";

    /**
     * 주어진 문자열의 숫자들을 구분자로 나누어 합산한 후 반환
     * 기본 구분자: 쉼표(,)와 콜론(:)
     * 커스텀 구분자: 문자열 앞부분의 "//"와 "\n" 사이에 위치
     *
     * @param input 구분자와 양수로 구성된 문자열
     * @return 숫자들의 합
     * @throws IllegalArgumentException 음수 입력, 잘못된 형식, 정수 범위 초과
     */
    public int calculate(String input) {
        if (input.isEmpty()) {
            return 0;
        }

        String delimiter = extractDelimiter(input);
        String numberStr = extractNumbers(input);
        String[] tokenArr = split(delimiter, numberStr);

        return addNumbers(tokenArr);
    }

    /**
     * 입력 문자열에서 구분자를 추출
     *
     * @param input 구분자와 양수로 구성된 문자열
     * @return 추출된 구분자 (기본: ",|:", 커스텀: "//"와 "\n" 사이의 문자)
     * @throws IllegalArgumentException 잘못된 커스텀 구분자 형식
     */
    private String extractDelimiter(String input) {
        if (!input.startsWith(CUSTOM_PREFIX)) {
            return DEFAULT_DELIMITER;
        }

        int endOfCustomIdx = input.indexOf(CUSTOM_SUFFIX);
        if (endOfCustomIdx != -1) { // 커스텀 구분자 형식인 경우
            return input.substring(2, endOfCustomIdx);
        } else { // 잘못된 커스텀 구분자 형식
            throw new IllegalArgumentException("유효하지 않은 커스텀 구분자 형식입니다. " +
                    "\\n이 존재하지 않거나 잘못된 문자열이 포함되어 있습니다.");
        }
    }

    /**
     * 커스텀 구분자 정의 부분 제거
     *
     * @param input 원본 문자열
     * @return 숫자 문자열(커스텀 구분자 정의 부분 제거)
     */
    private String extractNumbers(String input) {
        if (!input.startsWith(CUSTOM_PREFIX)) {
            return input;
        }

        int endOfCustomIdx = input.indexOf(CUSTOM_SUFFIX);
        // extractDelimiter에서 오류 검증 완료. endOfCustomIdx가 -1이 아님을 보장.
        return input.substring(endOfCustomIdx + 2);
    }

    /**
     * 구분자를 사용하여 문자열을 토큰 배열로 분리
     * 커스텀 구분자: 정규표현식 특수 문자 이스케이프 처리
     *
     * @param delimiter 구분자
     * @param numberStr 분리할 숫자 문자열
     * @return 분리된 토큰 배열
     */
    private String[] split(String delimiter, String numberStr) {
        if (delimiter.equals(DEFAULT_DELIMITER)) {
            return numberStr.split(delimiter);
        } else {
            // 커스텀 구분자가 정규표현식 특수 문자로 인식되는 것을 방지
            return numberStr.split(Pattern.quote(delimiter));
        }
    }

    /**
     * 토큰 배열의 모든 숫자를 합산
     * 빈 토큰은 무시, 각 토큰을 정수로 변환
     *
     * @param tokenArr 숫자 토큰 배열
     * @return 합산 결과
     * @throws IllegalArgumentException 숫자가 아닌 문자, 정수 범위 초과, 숫자가 음수
     */
    private int addNumbers(String[] tokenArr) {
        int sum = 0;

        for (String token : tokenArr) {
            token = token.trim();
            if (token.isEmpty()) {
                continue;
            }

            int value = parseInteger(token);
            validateNegativeNumber(value);
            sum += value;
        }

        return sum;
    }

    /**
     * 문자열을 정수로 파싱
     *
     * @param token 파싱할 문자열
     * @return 파싱된 정수값
     * @throws IllegalArgumentException 숫자가 아닌 문자, 정수 범위 초과
     */
    private int parseInteger(String token) {
        try {
            return Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("파싱된 토큰이 숫자가 아닌 문자이거나, " +
                    "정수 범위를 초과하였습니다. 토큰 원본: " + token);
        }
    }

    /**
     * 값이 음수인지 검증
     *
     * @param value 검증 대상 값
     * @throws IllegalArgumentException 숫자가 음수
     */
    private void validateNegativeNumber(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("입력된 숫자에 음수가 포함되어 있습니다: " + value);
        }
    }
}
