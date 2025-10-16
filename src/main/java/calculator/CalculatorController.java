package calculator;

import calculator.view.InputView;
import calculator.view.OutputView;

import java.util.List;

public class CalculatorController {

    private final InputView inputView;
    private final OutputView outputView;
    private final Separator separator;

    public CalculatorController(InputView inputView, OutputView outputView, Separator separator) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.separator = separator;
    }

    public void start() {
        outputView.printInputGuide();
        String input = inputView.getInput();

        // 커스텀 구분자 구하기
        String delimiter = separator.getCustomDelimiter(input);

        List<Integer> numbers = separator.getNumbers(input,
                delimiter != null ? delimiter : "[,:]");
    }
}
