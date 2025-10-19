package calculator;

import calculator.domin.Delimiter;
import calculator.io.Input;
import calculator.io.Output;
import calculator.service.CalculatorService;

public class Application {
    public static void main(String[] args) {
        CalculatorService calculatorService = new CalculatorService();

        String input = Input.getInput();
        Integer totalSum = calculatorService.run(input);
        Output.printResult(totalSum);
    }
}
