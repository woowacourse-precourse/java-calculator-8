package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        String[] tokens = split(input);
        int[] numbers = toIntArray(tokens);


        int result = 0;

        for(int i = 0;i<numbers.length;i++){
            result += numbers[i];
        }

        System.out.println("결과 : " + result);
    }

    private static String[] split(String input) {
        // 커스텀 구분자 패턴인지 확인
        input = input.replace("\\n", "\n");
        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\n");
            if (newlineIndex == -1) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
            }

            String customDelimiter = input.substring(2, newlineIndex);
            String calculatePart = input.substring(newlineIndex + 1);

            if (!calculatePart.matches("[0-9" + customDelimiter + "]*")) {
                throw new IllegalArgumentException("커스텀 구분자 외의 허용되지 않은 문자가 포함되어 있습니다.");
            }
            return calculatePart.split(Pattern.quote(customDelimiter));
        }

        if (!input.matches("[0-9,:]*")) {
            throw new IllegalArgumentException("잘못된 구분자가 포함되어 있습니다.");
        }

        // 기본 구분자(, :)
        return input.split(",|:");
    }

    private static int[] toIntArray(String[] tokens) {
        int[] result = new int[tokens.length];
        for (int i = 0; i < tokens.length; i++) {
            String token = tokens[i];
            if (token.isEmpty()) {
                result[i] = 0;
                continue;
            }

            try {
                int n = Integer.parseInt(token);
                if (n < 0) throw new IllegalArgumentException("음수는 입력 불가: " + n);
                result[i] = n;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
            }
        }

        return result;
    }
}
