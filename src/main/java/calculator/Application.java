package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        String replaceInput = input.replace(":", ",");
        int result;
        String[] numbers;
        int sum = 0;

        if (input.isEmpty()) {
            result = 0;
            System.out.println("결과 : " + result);
            return;
        } else if (input.startsWith("//")) {
            String delimter = input.substring(2, 3);
            String newInput = input.substring(5);
            numbers = newInput.split(delimter);

            for (int i = 0; i < numbers.length; i++) {
                try {
                    sum += Integer.parseInt(numbers[i]);
                    if (Integer.parseInt(numbers[i]) < 0) {
                        throw new IllegalArgumentException();
                    }
                }catch (NumberFormatException e) {
                    throw new IllegalArgumentException();
                }
            }
            System.out.println("결과 : " + sum);
        } else {
            numbers = replaceInput.split(",");

            for (int i = 0; i < numbers.length; i++) {
                try {
                    sum += Integer.parseInt(numbers[i]);
                    if (Integer.parseInt(numbers[i]) < 0) {
                        throw new IllegalArgumentException("오류");
                    }
                }catch (NumberFormatException e) {
                    throw new IllegalArgumentException();
                }
            }
            System.out.println("결과 : " + sum);
        }
    }
}