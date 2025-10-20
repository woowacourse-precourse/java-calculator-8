package calculator;

import calculator.domain.StringSumCalculator;
import calculator.domain.validator.InputValidator;
import calculator.view.InputView;
import calculator.view.OutputView;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = InputView.read();

        // 잘못된 입력 예외 처리
        new InputValidator().validate(input);

        // 계산
        int result = StringSumCalculator.add(input);

        OutputView.print(result);

    }
}
