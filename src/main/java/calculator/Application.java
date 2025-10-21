package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        Formatter.Formatted formatted = Formatter.getInstance().separateText(input, Set.of(',', ':'));
        String[] split = Splitter.getInstance().split(formatted.getSeperatedText(), formatted.getSeparators());
        int[] map = Mapper.getInstance().map(split);
        Formatter.Formatted formatted = Formatter.getInstance().separateText(input);
        int calculate = Calculator.getInstance().calculate(map);

        System.out.println("결과 : " + calculate);
    }
}
