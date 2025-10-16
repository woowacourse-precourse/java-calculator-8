package calculator;

import static calculator.constants.OutputViewMessage.ADD_INFO_GUIDANCE;
import static calculator.constants.OutputViewMessage.RESULT_INFO_GUIDANCE;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println(ADD_INFO_GUIDANCE.getMessage());
        String input = Console.readLine();

        Parser parser = new Parser();
        List<Operand> operands = parser.parse(input);

        Calculator calculator = new Calculator(operands);
        Operand operand = calculator.addAll();

        System.out.println(RESULT_INFO_GUIDANCE.getMessage() + operand);
    }
}
