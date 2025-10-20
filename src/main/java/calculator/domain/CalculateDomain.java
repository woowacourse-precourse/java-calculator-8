package calculator.domain;

public interface CalculateDomain {
    /**
     * 입력 문자열에서 숫자를 추출하고 합산한 결과를 반환합니다.
     *
     * @param text 구분자와 숫자가 포함된 문자열
     * @return 숫자의 합계
     */
    int calculate(String text);
}
