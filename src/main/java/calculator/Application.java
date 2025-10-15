package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        Parser parser = new Parser();
        String[] tokens = parser.parse(input);
        Operands operands = new Operands(tokens);

        Operand operand = operands.addAll();
        Long value = operand.getValue();
        System.out.println("결과 : " + value);
    }
}
