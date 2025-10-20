package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        String input = Console.readLine();

        if (isBlank(input)) return;

        if (input.contains("//") && input.contains("\\n")) {
            char delimeter = input.charAt(2);
            String charTostring = Character.toString(delimeter);
            String substring = input.substring(5);
            printResult(splitInput(substring.split("[" + charTostring + "]")));
            return;
        }

        printResult(splitInput(input.split(",|:|;")));
    }

    private static void printResult(int splitResult) {
        System.out.println("결과 : " + splitResult);
    }

    private static boolean isBlank(String input) {
        if (input.isBlank()) {
            printResult(0);
            return true;
        }
        return false;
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
