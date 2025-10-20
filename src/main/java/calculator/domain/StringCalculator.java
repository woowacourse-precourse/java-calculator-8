package calculator.domain;

import calculator.parser.NumberParser;
import calculator.parser.SeparatorParser;
import java.util.List;

/**
 * 문자열 기반 덧셈 계산기.
 * <p>
 * 입력 문자열에서 숫자와 구분자를 파싱하여 합계를 계산합니다. 기본 구분자는 쉼표(,)와 콜론(:)이며, {@code //커스텀구분자\n} 형식으로 커스텀 구분자를 지정할 수 있습니다.
 * </p>
 *
 * <p>예시:</p>
 * <pre>
 * StringCalculator.calculateSum("1,2,3");      // 6
 * StringCalculator.calculateSum("//;\n1;2;3"); // 6
 * </pre>
 *
 * <p>예외 상황:</p>
 * <ul>
 *   <li>커스텀 구분자 선언 형식이 잘못된 경우: {@link IllegalArgumentException}</li>
 *   <li>음수가 포함된 경우: {@link IllegalArgumentException}</li>
 *   <li>숫자 형식이 잘못된 경우: {@link IllegalArgumentException}</li>
 * </ul>
 */
public final class StringCalculator {

    // 유틸리티 클래스 인스턴스화 방지
    private StringCalculator() {
    }

    /**
     * 주어진 문자열을 파싱하여 모든 숫자의 합을 계산합니다.
     *
     * @param userInput 계산할 문자열 입력. null 또는 공백 문자열인 경우 0을 반환합니다.
     * @return 문자열에 포함된 모든 양의 정수의 합
     * @throws IllegalArgumentException 커스텀 구분자 선언 형식이 잘못된 경우, 음수가 포함된 경우, 숫자 형식이 잘못된 경우
     */
    public static long calculateSum(String userInput) {
        List<String> tokens = SeparatorParser.parseTokens(userInput);
        PositiveNumbers positiveNumbers = NumberParser.parsePositiveNumbers(tokens);
        return positiveNumbers.sum();
    }
}