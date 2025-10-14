package calculator;

import calculator.model.Calculator;
import calculator.model.Parser;
import calculator.view.InputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        Parser parser = new Parser();
        Calculator calculator = new Calculator();

        int[] res = parser.parse(inputView.readInput());
        System.out.println(calculator.getSum(res));
    }
}
