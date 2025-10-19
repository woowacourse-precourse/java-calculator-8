package calculator;

import calculator.domain.Calculator;

/**
 * 계산기 애플리케이션의 진입점.
 * Calculator를 통해 전체 기능을 실행한다.
 */
public class Application {
    public static void main(String[] args) {

        Calculator calculator = new Calculator();
        calculator.run();

    }
}
