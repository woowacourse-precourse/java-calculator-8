package calculator;

import calculator.controller.CalculatorController;
import calculator.model.AddOperation;
import calculator.model.Calculator;
import calculator.model.DelimiterPrefixRemover;
import calculator.model.DelimitersParser;
import calculator.model.NumbersParser;
import calculator.model.Operation;
import calculator.model.StringSpliter;
import calculator.util.InputValidator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {
        InputView inputView = new InputView();
        OutputView outputView = new OutputView();
        Calculator calculator = getCalculator();

        CalculatorController controller = new CalculatorController(inputView, outputView, calculator);
        controller.run();
    }

    private static Calculator getCalculator() {
        DelimitersParser delimitersParser = new DelimitersParser();
        DelimiterPrefixRemover prefixRemover = new DelimiterPrefixRemover();
        StringSpliter stringSpliter = new StringSpliter();
        InputValidator inputValidator = new InputValidator();
        NumbersParser numbersParser = new NumbersParser(inputValidator);
        Operation operation = new AddOperation();

        return new Calculator(
                delimitersParser,
                prefixRemover,
                stringSpliter,
                numbersParser,
                operation
        );
    }
}
