package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        try {
            System.out.print("덧셈할 문자열을 입력해 주세요.\n");
            String input = Console.readLine();
            int result = calculateSum(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("잘못된 입력입니다.");
        }
    }

    public static int calculateSum(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }

        String numbersPart = input;
        String delimiterRegex = "[,:]";

        if (input.startsWith("//")) {
            int newlineIdx = input.indexOf('\n');
            if (newlineIdx < 0) {
                throw new IllegalArgumentException();
            }
            String rawDelimiter = input.substring(2, newlineIdx);
            if (rawDelimiter.isEmpty()) {
                throw new IllegalArgumentException();
            }
            delimiterRegex = escapeForRegex(rawDelimiter);
            numbersPart = input.substring(newlineIdx + 1);
        }

        String[] tokens = numbersPart.split(delimiterRegex, -1);
        int sum = 0;

        for (String token : tokens) {
            String t = token.trim();

            if (t.isEmpty()) {
                throw new IllegalArgumentException();
            }
            if (!t.matches("\\d+")) {
                throw new IllegalArgumentException();
            }

            int value = Integer.parseInt(t);
            if (value < 0) {
                throw new IllegalArgumentException();
            }
            sum += value;
        }

        return sum;
    }

    private static String escapeForRegex(String s) {

        StringBuilder sb = new StringBuilder();
        for (char c : s.toCharArray()) {
            if ("[](){}.*+?$^|#\\".indexOf(c) >= 0) {
                sb.append('\\');
            }
            sb.append(c);
        }
        return sb.toString();
    }
}
