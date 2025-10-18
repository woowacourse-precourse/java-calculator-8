package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        String output = validateBlankInput(input);
        String[] values;

        if (output.startsWith("//")) {
            output = output.substring(2);
            String[] parse = output.split("\\\\n");

            String customDelimiter = parse[0];
            values = parse[1].split("[,:" + Pattern.quote(customDelimiter) + "]");
        } else {
            values = input.split("[,:]");
        }

        output = String.valueOf(sum(values));
        System.out.println("결과 : " + output);
    }

    private static int sum(String[] values) {
        int sum = 0;
        for (String value : values) {
            int valueInt = Integer.parseInt(value);

            validatePositive(valueInt);
            sum += valueInt;
        }
        return sum;
    }

    private static void validatePositive(int value) {
        if (value < 0) {
            throw new IllegalArgumentException();
        }
    }

    private static String validateBlankInput(String input) {
        if (input.isBlank()) {
            return "0";
        }
        return input;
    }

}
