package calculator;

import camp.nextstep.edu.missionutils.Console;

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
            values = parse[1].split(customDelimiter);
        } else {
            values = input.split("[,:]");
        }

        output = String.valueOf(sum(values));
        System.out.println(output);
    }

    private static int sum(String[] values) {
        int sum = 0;
        for (String value : values) {
            sum += Integer.parseInt(value);
        }
        return sum;
    }

    private static String validateBlankInput(String input) {
        if (input.isBlank()) {
            return "0";
        }
        return input;
    }

}
