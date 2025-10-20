package calculator;

import calculator.calculate.Calculate;
import calculator.parser.InputParser;

import static calculator.view.InputView.getUserInput;
import static calculator.view.OutputView.*;
import static calculator.view.OutputView.printResult;

public class Calculator {

    public void startCalculator() {
        printWelcome();

        while(true){
            String input = getUserInput();

            if(input.equals("guide")){
                printGuideLine();
            }
            else if(input.equals("custom")){
                printCustomSeparator();
            }
            else {
                var res = Calculate.sum(InputParser.converToIntegerList(input));
                printResult(res);
            }
        }
    }
}
