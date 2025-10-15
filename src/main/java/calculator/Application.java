package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        Parser parser = new Parser();
        String[] tokens = parser.parse(input);

        List<Operand> operands = Arrays.stream(tokens).map(Operand::new).toList();

        Operand operand = new Operand();
        for (Operand op : operands) {
            operand = operand.add(op);
        }

        Long value = operand.getValue();
        System.out.println("결과 : " + value);
    }
}
