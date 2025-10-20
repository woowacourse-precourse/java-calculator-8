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

            var input = getUserInput();

            switch (input.toLowerCase()) {
                case "guide" -> { printGuideLine(); continue;}
                case "custom" -> {printCustomSeparator(); continue;}
                case "exit" -> {endCalculator(); return;}
            }

            try {
                var res = Calculate.sum(InputParser.converToIntegerList(input));
                printResult(res);
            } catch(IllegalArgumentException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
