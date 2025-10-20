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
            throw new IllegalArgumentException("구분자와 숫자를 제대로 구분하여 입력해 주세요.");
        }

        for (String s : values) {
            if (Long.parseLong(s) < 0) {
                throw new IllegalArgumentException("문자열은 음수를 포함하지 않아야 합니다.");
            }
        }
    }
}


