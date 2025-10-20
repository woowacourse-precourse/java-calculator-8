package calculator.service;

import calculator.domain.CalculateDomain;
import calculator.domain.CalculateDomainImpl;

public class CalculateService {
    /**
     * 문자열을 입력받아 계산 결과를 반환합니다.
     *
     * @param input 계산할 문자열
     * @return 계산된 합계
     */
    public int calculate(String input) {
        CalculateDomain calculateDomain = new CalculateDomainImpl();

        return calculateDomain.calculate(input);
    }
}
