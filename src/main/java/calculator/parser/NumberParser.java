package calculator.parser;

import calculator.domain.PositiveNumbers;
import calculator.util.StringUtil;
import java.util.List;

/**
 * 문자열을 숫자로 변환하는 파서 유틸리티 클래스.
 * <p>
 * 입력된 문자열 리스트를 정수 리스트로 변환하며, 음수나 숫자 형식 오류 발생 시 예외를 던집니다.
 * </p>
 *
 * <p>예시:</p>
 * <pre>
 * NumberParser.parseNumbers(List.of("-1", "2", "3"));  // [-1, 2, 3]
 * NumberParser.parsePositiveNumbers(List.of("1","2","3")); // [1, 2, 3]
 * </pre>
 *
 * <p>예외 상황:</p>
 * <ul>
 *   <li>음수가 포함된 경우 {@link IllegalArgumentException}</li>
 *   <li>숫자 형식이 잘못된 경우 {@link IllegalArgumentException}</li>
 * </ul>
 */
public final class NumberParser {

    // 유틸리티 클래스 인스턴스화 방지
    private NumberParser() {
    }

    /**
     * 문자열 리스트를 정수 리스트로 변환합니다.
     * <p>빈 문자열은 0으로 처리합니다.</p>
     *
     * @param values 숫자 문자열 리스트
     * @return 변환된 정수 리스트
     * @throws IllegalArgumentException 숫자 형식이 잘못된 경우
     */
    public static List<Integer> parseNumbers(List<String> values) {
        return values.stream()
                .map(NumberParser::parse)
                .toList();
    }

    /**
     * 문자열 리스트를 PositiveNumbers로 변환합니다.
     *
     * @param values 숫자 문자열 리스트
     * @return PositiveNumbers 객체
     * @throws IllegalArgumentException 음수가 포함된 경우 또는 숫자 형식 오류 발생 시
     */
    public static PositiveNumbers parsePositiveNumbers(List<String> values) {
        return PositiveNumbers.of(parseNumbers(values));
    }

    /**
     * 단일 문자열을 정수로 변환합니다.
     * <p>빈 문자열은 0으로 처리하며, 숫자 형식 오류 시 예외를 던집니다.</p>
     *
     * @param str 변환할 문자열
     * @return 변환된 정수
     * @throws IllegalArgumentException 숫자 형식이 잘못된 경우
     */
    private static int parse(String str) {
        if (!StringUtil.hasText(str)) {
            return 0; // 정책상 빈 문자열은 0
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자 형식 오류: " + str, e);
        }
    }
}