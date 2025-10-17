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
            customSign = input.substring(2, nextLineIndex);
            input = input.substring(nextLineIndex + 1);
        }

        // 숫자, 구분자 분리
        String sign = ",|:";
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
            sum += Integer.parseInt(n);
        }

        // 결과
        System.out.println("결과 : " + sum);
    }
}
