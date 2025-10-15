package calculator;

import calculator.controller.StringCalculatorController;
import calculator.domain.StringCalculator;

public class Application {

    public static void main(String[] args) {
        new StringCalculatorController(new StringCalculator()).run();
    }
}