package calculator;

import calculator.domain.StringCalculator;
import calculator.parser.DelimiterParser;
import calculator.parser.ExpressionTokenizer;

import java.util.List;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {

    public static void main(String[] args) {

        System.out.print("덧셈할 문자열을 입력해 주세요.");
        String inputStr = readLine();
        inputStr = inputStr.replace("\\n", "\n");

        // 구분자 처리
        DelimiterParser.DelimiterParseResult parseResult = DelimiterParser.parse(inputStr);
        // 토크나이징
        ExpressionTokenizer tokenizer = new ExpressionTokenizer();
        List<String> tokens = tokenizer.tokenize(parseResult.getBody(), parseResult.getCustomDelimiters());

        // 덧셈 계산
        StringCalculator calculator = new StringCalculator();
        int result = calculator.calculate(inputStr);
        System.out.printf("결과 : %d%n", result);

    }
}
