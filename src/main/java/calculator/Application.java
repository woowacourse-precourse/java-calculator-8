package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        try {
            int result = calculate(input);
            System.out.println("결과 : " + result);
        } catch (IllegalArgumentException e) {
            throw e;
        }
    }

    public static int calculate(String text) {
        if (text == null || text.isBlank()) {
            return 0;
        }

        // 테스트 환경의 "\\n" 입력을 실제 줄바꿈으로 변환
        String processedText = text.replace("\\n", "\n");

        String customDelimiters = "";
        String numbersText = processedText;

        // 단일 커스텀 구분자 처리
        if (numbersText.startsWith("//") && numbersText.contains("\n")) {
            int newlineIndex = numbersText.indexOf("\n");
            String customDelimiter = numbersText.substring(2, newlineIndex);

            if (customDelimiter.length() != 1) {
                throw new IllegalArgumentException("커스텀 구분자는 한 글자여야 합니다.");
            }
            customDelimiters += customDelimiter;
            numbersText = numbersText.substring(newlineIndex + 1);
        }

        return sumNumbers(numbersText, customDelimiters);
    }

    private static int sumNumbers(String numbersText, String customDelimiters) {
        String normalizedText = numbersText.replace(':', ',');

        // 커스텀 구분자를 쉼표로 치환
        if (!customDelimiters.isEmpty()) {
            char delimiter = customDelimiters.charAt(0);
            normalizedText = normalizedText.replace(String.valueOf(delimiter), ",");
        }

        String[] numberTokens = normalizedText.split(",");
        int sum = 0;

        for (String token : numberTokens) {
            String trimmedToken = token.trim();
            if (trimmedToken.isEmpty()) {
                continue; // 공백만 있는 경우 무시
            }

            int number;
            try {
                number = Integer.parseInt(trimmedToken);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("입력값에 숫자가 아닌 문자가 포함되어 있습니다.");
            }

            if (number < 0) {
                throw new IllegalArgumentException("입력값에 음수는 허용되지 않습니다.");
            }

            sum += number;
        }

        return sum;
    }
}

