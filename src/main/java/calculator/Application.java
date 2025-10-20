package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        Console.close();

        Extractor extractor = new Extractor();
        Delimiter delimiter = extractor.extractDelimiter(input);
        List<Integer> numbers = extractor.extractNumbers(input, delimiter);

        Calculator calculator = new Calculator();
        int result = calculator.addAll(numbers);

        System.out.println("결과 : " + result);
    }
}
