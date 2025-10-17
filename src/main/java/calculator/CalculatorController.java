package calculator;

import calculator.service.Calculator;
import calculator.service.Separator;
import calculator.view.InputView;
import calculator.view.OutputView;

import java.util.List;

public class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;
    private final Separator separator;
    private final Calculator calculator;

    public CalculatorController(InputView inputView, OutputView outputView, Separator separator, Calculator calculator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.separator = separator;
        this.calculator = calculator;
    }

    public void start() {
        outputView.printInputGuide();
        String input = inputView.getInput();

        // 커스텀 구분자 구하기
        String delimiter = separator.getCustomDelimiter(input);

        List<Integer> numbers = separator.getNumbers(input, delimiter);

        int sum = calculator.sum(numbers);

        outputView.printSum(sum);
    }
}
