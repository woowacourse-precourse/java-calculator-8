package calculator.app;

import calculator.common.Result;

//계산기 서비스 인터페이스
public interface CalculatorService {
    Result calculate(String input);
}