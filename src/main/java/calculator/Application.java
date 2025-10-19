package calculator;

import calculator.parser.Parser;
import calculator.service.Adder;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        new Application().run();
    }

    private void run() {
        try {
            String input = InputView.read();
            int[] numberArray = Parser.parse(input);
            int sum = Adder.add(numberArray);
            OutputView.printNum(sum);

        } catch (IllegalArgumentException e) {
            OutputView.printError(e.getMessage());
        } catch (Exception e) {
            OutputView.printError("예상치 못한 오류가 발생했습니다: " + e.getMessage());
        }
    }
}
