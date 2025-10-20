package calculator;

import calculator.domain.StringSumCalculator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = InputView.read();

        int result = StringSumCalculator.add(input);

        OutputView.print(result);

    }
}
