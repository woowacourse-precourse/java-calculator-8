package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        if (input == null || input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        String delimiter = InputFormatValidator.validate(input);

        DelimiterParser parser = new DelimiterParser();
        DelimiterParser.ParsedInput parsed = parser.parse(input, delimiter);

        if (parsed.numbersText().isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        StringCalculator calculator = new StringCalculator();
        int result = calculator.calculate(parsed);

        System.out.println("결과 : " + result);
    }
}
