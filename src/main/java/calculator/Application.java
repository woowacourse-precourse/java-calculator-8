package calculator;

import calculator.model.Calculator;
import calculator.model.Delimiter;
import calculator.vo.CalculatorNumber;
import camp.nextstep.edu.missionutils.Console;

public class Application {

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Delimiter delimiter = new Delimiter();
        Calculator calculator = new Calculator(delimiter);

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String expression = Console.readLine();
        CalculatorNumber result = calculator.sum(expression);

        System.out.printf("결과 : %s", result.toString());
    }

}

