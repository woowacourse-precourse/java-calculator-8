package calculator;
import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        System.out.println(input);
        List<String> splitedInput = splitString(input);
        int sum = sum(splitedInput);
        System.out.println("결과 : " + sum);
    }

    private static int sum(List<String> splitedInput) {
        return splitedInput.stream()
                .mapToInt(Integer::parseInt)
                .sum();
    }

    private static List<String> splitString(String input) {
        List<String> stringList = List.of(input.split("[,:]"));
        return stringList;
    }
}
