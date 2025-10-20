package calculator.controller;

import calculator.model.CalculatorValue;
import calculator.model.CustomSeparatorFactory;
import calculator.model.DefaultSeparatorFactory;
import calculator.model.Numbers;
import calculator.model.SeparatorFactory;
import calculator.model.Separators;
import calculator.view.InputView;
import calculator.view.OutputView;
import java.util.ArrayList;
import java.util.List;

public class CalculatorController {
    private final InputView inputView;
    private final OutputView outputView;

    public CalculatorController(final InputView inputView,
                                final OutputView resultView) {
        this.inputView = inputView;
        this.outputView = resultView;
    }

    public void run() {
        outputView.printRequest();
        String input = inputView.input();
        CalculatorValue value = CalculatorValue.from(input);
        List<String> numbers = separate(value);
        String result = calculate(numbers);
        outputView.printResult(result);
    }

    private List<String> separate(CalculatorValue value) {
        List<SeparatorFactory> factories = new ArrayList<>();
        factories.add(new DefaultSeparatorFactory());
        factories.add(CustomSeparatorFactory.from(value));
        Separators separators = Separators.from(factories);
        return separators.separate(value);
    }

    private String calculate(List<String> values) {
        return Numbers.from(values)
                .sum();
    }
}
