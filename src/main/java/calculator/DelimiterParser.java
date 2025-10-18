package calculator;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

/**
 * 문자열 파싱 전용 유틸리티 클래스
 */
class DelimiterParser {

    // 기본 구분자
    private static final String DEFAULT_DELIMITERS = ",:";

    // 유틸리티 클래스 객체 생성 및 상속 방지
    private DelimiterParser() {
        throw new AssertionError();
    }

    /**
     * line에 구분자를 적용하여 분리된 숫자를 추출하는 메서드
     *
     * @param line
     * @return 추출한 숫자로 이루어진 List
     */
    public static List<BigInteger> parse(String line) {
        String[] numbers = line.split("[" + DEFAULT_DELIMITERS + "]", -1);

        List<BigInteger> result = new ArrayList<>();
        for (String number : numbers) {
            if (number.isEmpty()) continue;

            try {
                BigInteger bigInteger = new BigInteger(number);
                if (bigInteger.signum() < 0) {
                    throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
                }

                result.add(bigInteger);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("잘못된 입력값입니다.");
            }
        }

        return result;
    }
}
