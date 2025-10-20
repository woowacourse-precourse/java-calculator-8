package calculator;

import calculator.calculate.Calculate;
import calculator.parser.InputParser;

import static calculator.view.InputView.getUserInput;
import static calculator.view.OutputView.printResult;

public class Calculator {

    public void startCalculator() {

        var input = getUserInput();

        var res = Calculate.sum(InputParser.converToIntegerList(input));
        printResult(res);

    }
}
