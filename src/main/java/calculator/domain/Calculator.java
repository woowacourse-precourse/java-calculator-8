package calculator.domain;

import java.util.Arrays;
import java.util.regex.Pattern;

public class Calculator {
    public int add(String string) {
        if (string.isBlank()) {
            return 0;
        }

        /** 먼저 커스텀 구분자로 숫자를 분리하는지 확인한 후
         * 커스텀 구분자가 아니면 기본 구분자로 숫자를 분리합니다
         */
        // 커스텀 구분자(//와 \n 사이)로 숫자를 분리하기
        if (string.startsWith("//")) {
            int separatorEndIndex = string.indexOf("\\n");

            if (separatorEndIndex != -1) {
                // //와 \n 사이니까 인덱스 2부터 separatorEndIndex까지
                String CustomSeparator = string.substring(2, separatorEndIndex);

                // 확인된 커스텀 구분자로 이제 체크해봐야 할 계산할 식
                String expression = string.substring(separatorEndIndex + 2);

                return resultSum(expression.split(Pattern.quote(CustomSeparator)));
            }
        }

        // 기본 구분자(쉼표(,) 또는 콜론(:))로 숫자 분리하기
        String[] numbers = string.split("[,:]");

        return resultSum(numbers);
    }

    // 리턴할 양수의 합의 결과
    private int resultSum(String[] numbers) {
        return Arrays
                .stream(numbers)
                .mapToInt(this::stringToPositiveNumber)
                .sum();
    }

    private int stringToPositiveNumber(String expression) {
        int number = parseNumber(expression);
        validatePositiveNumber(number);

        return number;
    }

    private int parseNumber(String expression) {
        try {
            return Integer.parseInt(expression);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자만 입력하세요.");
        }
    }

    private void validatePositiveNumber(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("양수만 입력하세요.");
        }
    }
}
