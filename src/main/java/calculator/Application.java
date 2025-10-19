package calculator;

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
                int res = Integer.parseInt(input);
                printResult(res);
            }
        }
    }
}
