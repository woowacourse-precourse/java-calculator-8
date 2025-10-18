package calculator;

import calculator.io.Input;
import calculator.io.Output;
import calculator.parser.Parser;

public class AppController {

    private final Parser parser;
    private final Output output;

    public AppController(Input input, Output output) {
        parser = new Parser(input.readLine());
        this.output = output;
    }

    public void run() {
        // 값이 공백 | 빈 문자열 | null 일 경우
        if (parser.getVal() == null) {
            output.output(0);
            return;
        }

        // 커스텀 구분자 or 기본 구분자
        parser.isCustomDelimiterFormat();
        output.output(parser.getToken()); // 토큰 합계 출력
    }
}
