package calculator;


import calculator.view.InputView;
import calculator.view.OutputView;

public class Calculator {
    private final Validator validator;
    private final InputView inputView;
    private final OutputView outputView;
    private  final NumberParser numberParser;
    public Calculator(Validator validator, InputView inputView, OutputView outputView, NumberParser numberParser) {
        this.validator = validator;
        this.inputView = inputView;
        this.outputView = outputView;
        this.numberParser = numberParser;
    }

    public void run() {
        outputView.printRequestMessage();
        String input = inputView.readInput();
        if (validator.validateInputIsEmpty(input)) {
            outputView.printResult(0);
            return;
        }

        String[] numbers = numberParser.parseNumbers(input);
        long result = sum(numbers);
        outputView.printResult(result);
    }
    public long sum(String[] numbers) {
        long sum = 0;
        for (String number : numbers) {
            sum += validator.validateAndParseNumber(number);
        }
        return sum;
    }
}
