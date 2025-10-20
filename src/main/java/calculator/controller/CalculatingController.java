package calculator.controller;

import calculator.service.SeparatingServices;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.List;

public class CalculatingController {
    private final InputView inputView;
    private final OutputView outputView;
    private final SeparatingServices separatingServices;

    public CalculatingController(InputView inputView, OutputView outputView, SeparatingServices separatingServices) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.separatingServices = separatingServices;
    }

    public void run() {
        String input = inputView.inputValue();
        List<String> numbers = separatingServices.separateNumbers(input);
        outputView.printResult(sum(numbers));
    }

    private Long sum(List<String> numbers) {
        validateNumbers(numbers);

        if (numbers.size() < 2) {
            return 0L;
        }

        return numbers.stream()
                .map(Long::parseLong)
                .mapToLong(i -> i)
                .sum();
    }

    private void validateNumbers(List<String> values) {
        try {
            for (String s : values) {
                Long.parseLong(s);
            }
        } catch (NumberFormatException exception) {
            throw new IllegalArgumentException();
        }
    }
}


