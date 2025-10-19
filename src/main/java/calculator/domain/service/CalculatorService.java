package calculator.domain.service;

import calculator.domain.model.Calculator;
import calculator.io.Input;
import calculator.io.Output;
import calculator.util.DefaultDelimiterConstant;

public class CalculatorService {

    public void calculateSum() {
        // 초기 실행 메시지 출력
        Output.printOnboardingMessage();

        // 사용자 입력 받기
        String input = Input.getInput();

        // Calculator 인스턴스 생성
        Calculator calculator = Calculator.create();

        // 입력이 빈 문자열이 아닌 경우
        if (!input.isBlank()) {
            // 기본 구분자(콤마, 콜론)로 문자열 분리
            String[] numbers = input.split(DefaultDelimiterConstant.DEFAULT_DELIMITERS);

            // 각 숫자 문자열을 더하기
            for (String number : numbers) {
                calculator = calculator.sum(number);
            }
        }

        // 결과 출력
        Output.printResult(calculator.getValue());
    }

}
