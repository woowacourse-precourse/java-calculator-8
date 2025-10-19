package calculator;

import calculator.controller.Controller;
import calculator.model.ExpressionTokenizer;
import calculator.model.StringCalculator;

public class Application {
    public static void main(String[] args) {
        Controller controller = new Controller(new StringCalculator(new ExpressionTokenizer()));

        controller.run();
    }
}
