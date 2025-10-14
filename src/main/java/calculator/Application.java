package calculator;

import calculator.model.Calculator;
import calculator.model.Parser;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        Parser parser = new Parser();
        Calculator calculator = new Calculator();

        int[] nums = parser.parse(inputView.readInput());
        int res = calculator.getSum(nums);
        outputView.printResult(res);
    }
}
