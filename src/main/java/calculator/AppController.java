package calculator;

import static calculator.validation.Validator.isNullOrBlank;

import calculator.io.Input;
import calculator.io.Output;
import calculator.parser.Parser;

public class AppController {

    private final Parser parser;
    private final Output output = new Output();

    public AppController() {
        parser = new Parser(Input.readLine());
    }

    public void run() {
        // 값이 공백 | 빈 문자열 | null 일 경우
        if (isNullOrBlank(parser.getInput())) {
            output.output(0);
            return;
        }

        // 커스텀 구분자 O -> 커스텀 구분자 추가!
        // 커스텀 구분자 x -> 커스텀 구분자 시도하다 실패한 경우 예외처리
        if (parser.isCustomDelimiterFormat()) {
            parser.addCustomParser();
        } else {
            parser.validateCustomDelimiterFormat();
        }

        // 결정된 구부자들로 문자열을 분리하여 토큰 리스트 얻기
        String[] token = parser.parse();

        // 토큰 합계 출력
        output.output(token);
    }
}
