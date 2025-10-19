package calculator;

import static calculator.io.Output.output;
import static calculator.validation.Validator.isCustomDelimiterFormat;
import static calculator.validation.Validator.isNullOrBlank;

import calculator.io.Input;
import calculator.parser.Parser;
import java.util.List;

public class AppController {

    public void run() {
        String input = Input.readLine();

        // 값이 공백 | 빈 문자열 | null 일 경우
        if (isNullOrBlank(input)) {
            output(0);
            return;
        }

        // 구분자 클래스 생성
        Parser parser = new Parser(input);

        // 입력 값이 커스텀 구분자 O -> 커스텀 구분자 추가!
        // x -> 커스텀 구분자 시도하다 실패한 경우 예외처리
        if (isCustomDelimiterFormat(input)) {
            parser.addCustomParser();
        }

        // 결정된 구분자들로 문자열을 분리하여 토큰 리스트 얻고, 숫자 형태로 변환하여 리스트에 담음
        List<Integer> numbers = parser.parseToNumbers();

        // 숫자들의 합
        int result = parser.sum(numbers);

        // 합계 출력
        output(result);
    }
}
