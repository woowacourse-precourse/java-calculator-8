package calculator;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = readLine();

        List<String> delimiter = new ArrayList<>(List.of(",", ":"));
        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\\n");

            if (newlineIndex != -1) {
                String delimiterStr = input.substring(2, newlineIndex);
                delimiter.add(delimiterStr);
                input = input.substring(newlineIndex + 2);
            }
        }

        StringBuilder regexBuilder = new StringBuilder();
        regexBuilder.append("[");
        for (String delim: delimiter) {
            regexBuilder.append(delim);
        }
        regexBuilder.append("]");

        String regex = regexBuilder.toString();
        String[] numbers = input.split(regex);

        int answer = 0;
        for (String number: numbers) {
            if (number.isEmpty()) {
                continue;
            }
            answer += Integer.parseInt(number);
        }

        System.out.println("결과 : " + answer);
    }
}
