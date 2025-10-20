package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String input = Console.readLine();

        if (input.isBlank()) {
            System.out.println(0);
            return;
        }

        if (input.contains("//") && input.contains("\\n")) {
            // custom delimeter
            char c = input.charAt(2);
            String string = Character.toString(c);
            String s1 = "[" + string + "]";
            String substring = input.substring(5);
            System.out.println("결과 : " + splitInput(substring.split(s1)));
            return;
        }

        System.out.println(splitInput(input.split(",|:|;")));
    }

    private static void findNegative(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("잘못된 값을 입력했습니다.");
        }
    }

    private static int splitInput(String[] split) {
        int sum = 0;

        for (String s : split) {
            Integer i = Integer.valueOf(s);
            findNegative(i);
            sum += i;
        }

        return sum;
    }
}
