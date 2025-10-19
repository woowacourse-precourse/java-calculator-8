package calculator;

import calculator.domain.service.CalculatorService;

public class Application {
    public static void main(String[] args) {
        new CalculatorService().calculateSum();
    }
}
