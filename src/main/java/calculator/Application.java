package calculator;

import camp.nextstep.edu.missionutils.Console;


public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();


        Application app = new Application();
        String result = app.calculate(input);

        System.out.println("결과 : " + result);

    }

    String calculate(String input) {
        if (input == null || input.isEmpty()) {
            return "0";
        }

        String delimiter = ",|:";

        if (input.startsWith("//")) {
            input = input.replace("\\n", "\n");

            int lastDelimiterIndex = input.indexOf("\n");
            String customDelimiter = input.substring(2,lastDelimiterIndex);
            input = input.substring(lastDelimiterIndex+1);

            input = input.replace(customDelimiter,",");
            delimiter = ",";

        }


        String[] numbers = input.split(delimiter);

        int sum = 0;

        for (String number : numbers) {
            try {
                int num = Integer.parseInt(number);
                if (num < 0) {
                    throw new IllegalArgumentException("음수를 사용할수 없습니다");
                }
                sum += num;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자만 입력가능합니다");
            }
        }
        return "" + sum;

    }
}
