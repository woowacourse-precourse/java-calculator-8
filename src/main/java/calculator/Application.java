package calculator;

import calculator.domain.StringCalculator;
import calculator.parser.DelimiterParser;
import calculator.parser.ExpressionTokenizer;

import java.util.List;

import static camp.nextstep.edu.missionutils.Console.readLine;

public class Application {

    public static void main(String[] args) {

        // 사용자 입력 처리
        System.out.print("덧셈할 문자열을 입력해 주세요.");
        String inputStr = readLine();
        inputStr = inputStr.replace("\\n", "\n");
        System.out.println("입력된 문자열 : " + inputStr);

        DelimiterParser.DelimiterParseResult parseResult = DelimiterParser.parse(inputStr);

        ExpressionTokenizer tokenizer = new ExpressionTokenizer();
        List<String> tokens = tokenizer.tokenize(parseResult.getBody(), parseResult.getCustom_delimiters());

        System.out.println(tokens);


        // 숫자 추출
        StringCalculator calculator = new StringCalculator();
        int result = calculator.calculate(inputStr);
        System.out.printf("결과 : %d%n", result);


        // 덧셈 계산


        // 결과 출력
    }
}
