package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        String input;

        // 입력
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        input = Console.readLine();
        input = input.replace("\\n", "\n");

        // 커스텀 구분자 처리
        String customSign = "";
        if (input.startsWith("//")) {
            int nextLineIndex = input.indexOf("\n");
            // 커스텀 구분자 형식 예외 처리
            if (nextLineIndex == -1) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
            }
            customSign = input.substring(2, nextLineIndex);
            // 커스텀 구분자 공백 예외 처리
            if (customSign.isEmpty()) {
                throw new IllegalArgumentException("커스텀 구분자가 비어 있습니다.");
            }
            input = input.substring(nextLineIndex + 1);
        }

        // 숫자, 구분자 분리
        String sign = "[,:]";
        if (!customSign.isEmpty()) {
            sign += "|" + Pattern.quote(customSign);
        }

        // 숫자 합산
        long sum = 0;
        String[] numbers = input.split(sign);
        for (String n : numbers) {
            if (n == null || n.isEmpty()) {
                continue;
            }
            try {
                int number = Integer.parseInt(n);
                // 음수 예외 처리
                if (number < 0) {
                    throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
                }
                sum += number;
            } catch (NumberFormatException e) {
                // 숫자 아닌 값 예외 처리
                throw new IllegalArgumentException("숫자 아닌 값이 입력되었습니다: " + n);
            }
        }

        // 결과 출력
        System.out.println("결과 : " + sum);
    }
}
