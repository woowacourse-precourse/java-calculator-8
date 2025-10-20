package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        SeparatorProcessor separatorProcessor = new SeparatorProcessor();
        List<Separator> separators = separatorProcessor.makeSeparator(input);
        WordParser wordParser = new WordParser(separators);
        CalculationMachine calculationMachine = new CalculationMachine(wordParser);
        String result = calculationMachine.calculate(input);
        System.out.println("결과 : "+result);
    }
}
