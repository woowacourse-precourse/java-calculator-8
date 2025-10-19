package calculator;

import calculator.controller.Controller;
import calculator.controller.InputParser;
import calculator.model.ExpressionTokenizer;
import calculator.model.StringCalculator;

public class Application {
    public static void main(String[] args) {
        ExpressionTokenizer tokenizer = new ExpressionTokenizer();
        StringCalculator calculator = new StringCalculator(tokenizer);
        InputParser inputParser = new InputParser();
        Controller controller = new Controller(calculator, inputParser);

        controller.run();
    }
}
