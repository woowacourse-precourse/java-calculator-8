package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;

public class Application {

    public static void main(String[] args) {
        String rawInput = Console.readLine();
        String[] commands = rawInput.split("\\\\n", -1);
        ArrayList<Integer> numbers = new ArrayList<Integer>();

        if (commands.length > 2) {
            // error - "\n"이 2개 이상 있는 경우
            return;
        } else {
            String[] numberField = {commands[0]};

            if (commands.length == 2) {
                // 커스텀 구분자가 있을 수 있는 경우
                if (commands[0].substring(0, 2).equals("//")) {
                    String separator = commands[0].substring(2);
                    numberField = commands[1].split(separator, -1);
                } else {
                    // error - "\n"만 있는 경우
                    return;
                }
            }

            for (String stringSeparatedByCustomSeparator : numberField) {
                for (String stringSeparatedByComma : stringSeparatedByCustomSeparator.split(",")) {
                    for (String stringSeparatedByColon : stringSeparatedByComma.split(":")) {
                        numbers.add(stringSeparatedByColon.equals("") ? 0 : Integer.parseInt(stringSeparatedByColon));
                    }
                }
            }
        }

        int total = 0;
        for (int number : numbers) {
            total += number;
        }
        System.out.println("결과 : " + total);
    }
}
