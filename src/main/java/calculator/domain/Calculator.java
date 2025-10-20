package calculator.domain;

/**
 * 문자열 기반 계산기의 공통 계약(contract)을 정의하는 인터페이스.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.16
 */
public interface Calculator {

    /**
     * 주어진 문자열을 해석하여 계산을 수행한다.
     *
     * @param text 계산할 대상 문자열
     * @return 계산이 완료된 정수 결과
     */
    int calculate(String text);
}