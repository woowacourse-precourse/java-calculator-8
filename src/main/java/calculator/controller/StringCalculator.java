package calculator.controller;

import calculator.domain.calculate.Calculable;
import calculator.domain.parse.DelimiterParser;
import calculator.domain.parse.NumberParser;
import calculator.domain.parse.dto.ParingResult;
import calculator.view.InputHandler;
import calculator.view.OutputHandler;
import java.util.List;

public class StringCalculator {

    private final InputHandler inputHandler;
    private final DelimiterParser delimiterParser;
    private final NumberParser numberParser;
    private final Calculable calculable;
    private final OutputHandler outputHandler;

    public StringCalculator(
            InputHandler inputHandler,
            DelimiterParser delimiterParser,
            NumberParser numberParser,
            Calculable calculable,
            OutputHandler outputHandler
    ) {
        this.inputHandler = inputHandler;
        this.delimiterParser = delimiterParser;
        this.numberParser = numberParser;
        this.calculable = calculable;
        this.outputHandler = outputHandler;
    }

    public void run() {

        String input = inputHandler.readInput();

        ParingResult paringResult = delimiterParser.parse(input);

        List<Integer> numbers = numberParser.parse(paringResult);

        int result = calculable.calculate(numbers);

        outputHandler.printResult(result);
    }
}
