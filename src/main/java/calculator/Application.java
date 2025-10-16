package calculator;

import static calculator.constants.OutputViewMessage.ADD_INFO_GUIDANCE;
import static calculator.constants.OutputViewMessage.RESULT_INFO_GUIDANCE;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println(ADD_INFO_GUIDANCE.getMessage());
        String input = Console.readLine();

        Parser parser = new Parser();
        String[] tokens = parser.parse(input);

        Calculator calculator = new Calculator(tokens);
        Operand operand = calculator.addAll();

        System.out.println(RESULT_INFO_GUIDANCE.getMessage() + operand);
    }
}
