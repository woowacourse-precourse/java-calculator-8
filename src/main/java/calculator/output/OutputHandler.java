package calculator.output;

import calculator.config.CalculatorConfig;

/**
 * 계산 결과를 출력한다.
 * 5. print() 메소드 구현
 */
public class OutputHandler {

    /**
     * 계산된 결과값을 매개변수로 받는다.
     * "결과 : " 형식으로 출력한다.
     */
    public void print(long result)
    {
        System.out.println(CalculatorConfig.RESULT_OUTPUT_FORMAT+result);
    }
}

