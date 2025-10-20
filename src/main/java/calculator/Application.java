package calculator;

import calculator.model.Calculator;
import calculator.model.Delimiter;
import calculator.vo.CalculatorNumber;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Application {

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        Delimiter delimiter = new Delimiter();
        Calculator calculator = new Calculator(delimiter);

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        try {
            String expression = br.readLine();
            CalculatorNumber result = calculator.sum(expression);


            System.out.printf("결과 : %s", result.toString());
        } catch (IOException e) {
            throw new IllegalArgumentException(e);
        }
    }

}

