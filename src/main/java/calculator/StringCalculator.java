package calculator;

import calculator.view.InputView;
import calculator.view.OutputView;

public class StringCalculator {

    private final InputView inputView = new InputView();
    private final OutputView outputView = new OutputView();
    private final InputParser inputParser = new InputParser();
    private final Calculator calculator = new Calculator();

    public void run() {
        // 1. 입력
        String input = inputView.readInput();
        // 2. 파싱
        String[] numberStrings = inputParser.parse(input);
        // 3. 계산
        int sum = calculator.calculateSum(numberStrings);
        // 4. 출력
        outputView.printResult(sum);
    }
}
