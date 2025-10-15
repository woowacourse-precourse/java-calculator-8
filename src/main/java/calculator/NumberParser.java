package calculator;

import java.math.BigDecimal;

/**
 * <h2>숫자 파싱 및 검증 클래스</h2>
 * 입력 프로세스에서 숫자 파싱 및 검증을 담당합니다.
 *
 * @author Jaeik
 * @since 2025.10.15
 */
public class NumberParser {

    /**
     * <h3>숫자 파싱</h3>
     * <p>문자열 배열을 Number 배열로 변환합니다.</p>
     *
     * @param parsedTokens 문자열 배열
     * @return Number 파싱된 숫자 배열
     * @author Jaeik
     * @since 2025.10.15
     */
    public Number[] parseNumbers(String[] parsedTokens) {
        Number[] numbers = new Number[parsedTokens.length];

        try {
            int index = 0;
            for (String parsedToken : parsedTokens) { // 파싱
                numbers[index++] = validateNumber(parsedToken); // 검증
            }
        } catch (NumberFormatException e) {
            return ExceptionGenerator.throwException("숫자 형식이 맞지 않습니다.");
        }
        return numbers;
    }

    /**
     * <h3>숫자 검증</h3>
     * <p>공백, 정밀도, 검증을 수행합니다.</p>
     * <p>15자리 이상은 BigDecimal, 미만은 double로 변환합니다.</p>
     *
     *
     * @param parsedToken 파싱된 문자열
     * @return Number 숫자 객체
     * @author Jaeik
     * @since 2025.10.15
     */
    private Number validateNumber(String parsedToken) {
        String trimmedToken = parsedToken.trim(); // 공백 제거

        if (trimmedToken.isEmpty()) { // 공백 검증
            return  0.0;
        }

        if (trimmedToken.length() >= 15) {  // 정밀도 검증 15자리 이상이면 BigDecimal 사용
            return validateAndConvertBigDecimal(trimmedToken);
        } else {
            return validateAndConvertDouble(trimmedToken);
        }
    }

    /**
     * <h3>BigDecimal 검증</h3>
     * BigDecimal의 경우 양수 검증과 숫자 크기 검증을 시행합니다.
     *
     * @param trimmedToken 공백이 제거된 문자열
     * @return BigDecimal 객체
     * @author Jaeik
     * @since 2025-10-15
     */
    private BigDecimal validateAndConvertBigDecimal(String trimmedToken) {
        BigDecimal decimal = new BigDecimal(trimmedToken);

        if (decimal.compareTo(BigDecimal.ZERO) <= 0) { // 양수 검증
            return ExceptionGenerator.throwException("양수만 입력할 수 있습니다.");
        }

        if (decimal.compareTo(new BigDecimal(Double.MAX_VALUE)) > 0) { // 숫자 크기 검증
            return ExceptionGenerator.throwException("double의 최댓값을 초과하는 숫자는 입력할 수 없습니다.");
        }

        return decimal;
    }

    /**
     * <h3>double 검증</h3>
     * double의 경우 숫자 크기 검증을 시행합니다.
     *
     * @param trimmedToken 공백이 제거된 문자열
     * @return double 숫자
     * @author Jaeik
     * @since 2025-10-15
     */
    private double validateAndConvertDouble(String trimmedToken) {
        double value = Double.parseDouble(trimmedToken);

        if (value <= 0) { // 숫자크기 검증
            return ExceptionGenerator.throwException("양수만 입력할 수 있습니다.");
        }

        return value;
    }
}
