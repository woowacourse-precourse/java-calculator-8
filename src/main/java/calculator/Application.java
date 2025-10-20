package calculator;

import calculator.domain.Operator;
import calculator.domain.Parser;
import calculator.domain.Validator;
import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        Parser parser = new Parser(input);
        List<String> list = parser.parse();

        Validator validator = new Validator(list);
        list = validator.validateValue();

        Operator operator = new Operator(list);
        System.out.printf("결과 : %d", operator.calculateSum());
    }
}