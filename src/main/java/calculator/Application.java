package calculator;

import calculator.calculate.Calculate;
import calculator.parser.InputParser;

import static calculator.view.InputView.getUserInput;
import static calculator.view.OutputView.*;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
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
                int res = Calculate.sum(InputParser.converToIntegerList(input));
                printResult(res);
            }
        }
    }
}
