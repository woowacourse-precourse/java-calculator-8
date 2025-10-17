package calculator.output;

import java.math.BigDecimal;

/**
 * <h2>출력 서비스 클래스</h2>
 * 출력 처리를 진행합니다.
 *
 * @author Jaeik
 * @since 2025.10.17
 */
public class OutputService {

    /**
     * <h3>출력 프로세스</h3>
     * 계산 결과를 받아서 적절한 형식으로 변환하여 반환합니다.
     * <p>BigDecimal일 경우 지수 표기법을 사용하고, double일 경우 기본 숫자 표기를 사용합니다.</p>
     * <p>소숫점이 0일 경우 정수만 반환합니다.</p>
     *
     * @param number 계산 결과 (BigDecimal 또는 Double)
     * @return 형식화된 결과 문자열
     * @author Jaeik
     * @since 2025.10.17
     */
    public String outputProcess(Number number) {
        if (number instanceof BigDecimal bigDecimal) {
            return formatBigDecimal(bigDecimal);
        } else {
            return formatDouble(number.doubleValue());
        }
    }

    /**
     * <h3>BigDecimal 출력 처리</h3>
     * <p>BigDecimal 값을 지수 표기법을 활용하여 나타냅니다.</p>
     *
     * @param bigDecimal 형식화할 BigDecimal 값
     * @return 형식화된 문자열
     * @author Jaeik
     * @since 2025.10.17
     */
    private String formatBigDecimal(BigDecimal bigDecimal) {
        // 소숫점이 0이면 정수만 반환
        if (bigDecimal.stripTrailingZeros().scale() <= 0) {
            return bigDecimal.toBigInteger().toString();
        }
        // 지수 표기법 사용
        return bigDecimal.toPlainString();
    }

    /**
     * <h3>Double 출력 처리</h3>
     * <p>double 값을 기본 숫자 표기로 나타냅니다.</p>
     *
     * @param value 형식화할 double 값
     * @return 형식화된 문자열
     * @author Jaeik
     * @since 2025.10.17
     */
    private String formatDouble(double value) {
        // 소숫점이 0이면 정수만 반환
        if (value == Math.floor(value) && !Double.isInfinite(value)) {
            return String.valueOf((long) value);
        }
        return String.valueOf(value);
    }
}
