package calculator;

import static camp.nextstep.edu.missionutils.Console.readLine;

import java.util.ArrayList;
import java.util.List;

public class Application {
    public static void main(String[] args) {
        try {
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
            for (String delim : delimiter) {
                regexBuilder.append(delim);
            }
            regexBuilder.append("]");

            String regex = regexBuilder.toString();
            String[] numbers = input.split(regex);

            int answer = 0;
            for (String number : numbers) {
                if (number.isEmpty()) {
                    continue;
                }
                int n = Integer.parseInt(number);
                if (n < 0) {
                    throw new IllegalArgumentException();
                }
                answer += n;
            }

            System.out.println("결과 : " + answer);
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException();
        }
    }
}
