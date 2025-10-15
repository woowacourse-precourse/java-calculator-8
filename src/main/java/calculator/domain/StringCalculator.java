package calculator.domain;

import calculator.util.Splitter;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.Arrays;

public class StringCalculator {

    public void run() {
        Splitter splitter = new Splitter();
        int[] numbers = splitter.separate(InputView.inputValue());
        OutputView.printResult(sum(numbers));
    }

    private int sum(int[] numbers) {
        return Arrays.stream(numbers)
                .sum();
    }
}
