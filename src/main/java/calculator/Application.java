package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {

    private static final String DEFAULT_DELIMITERS = ",|:";

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        int result = add(input);

        System.out.println("결과 : " + result);
    }

    private static int add(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        String[] numbers = split(text);
        int sum = 0;

        for (String numStr : numbers) {
            int number = parseNumber(numStr);
            sum += number;
        }
        return sum;
    }

        private static String[] split(String text) {
            return text.split(DEFAULT_DELIMITERS, -1);
        }
        private static int parseNumber(String numStr) {
            if (numStr.isEmpty()){
                return 0;
            }

            try {
                return Integer.parseInt(numStr);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("잘못된 입력");
            }
        }
    }

