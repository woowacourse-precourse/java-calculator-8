package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        String output = validateBlankInput(input);

        if (output.startsWith("//")) {
            output = output.substring(2);
            String[] parse = output.split("\\\\n");

            String customDelimiter = parse[0];
            String[] values = parse[1].split(customDelimiter);

        } else {
            String[] values = input.split("[,:]");

        }

        System.out.println(output);
    }

    private static String validateBlankInput(String input) {
        if (input.isBlank()) {
            return "0";
        }
        return input;
    }

}
