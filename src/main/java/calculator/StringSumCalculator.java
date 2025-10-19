package calculator;

import java.math.BigInteger;

/**
 * 문자열 덧셈 계산기 클래스
 */
public class StringSumCalculator {

    // 유틸리티 클래스 객체 생성 및 상속 방지
    private StringSumCalculator() {
        throw new AssertionError();
    }

    /**
     * DelimiterParser의 파싱 결과인 숫자 리스트의 합을 계산하는 메서드
     *
     * @param line
     * @return 문자열의 숫자의 합
     */
    public static BigInteger calculate(String line) {
        return DelimiterParser.parse(line).stream()
                .reduce(BigInteger.ZERO, BigInteger::add);
    }
}
