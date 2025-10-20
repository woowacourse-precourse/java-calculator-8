package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        try {
            String input = Console.readLine();
            int result = calculate(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            System.out.println("에러 : " + e.getMessage());
            System.exit(1);
        }

    }

    private static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("입력값이 비어 있습니다.");
        }

        String[] numbers = input.split(",|:");
        int sum = 0;

        for (String number : numbers) {
            sum += Integer.parseInt(number); // 예외처리는 3단계에서 처리
        }

        return sum;
    }
}