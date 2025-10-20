package calculator;

import calculator.controller.CalculatorController;

public class Application {
    public static void main(String[] args) {
        CalculatorController calculatorController = new CalculatorController();
        String input = calculatorController.run();
        System.out.println("입력된 문자열: " + input);
    }
}
