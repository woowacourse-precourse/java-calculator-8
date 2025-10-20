package calculator.domain;

import java.util.Arrays;
import java.util.regex.Pattern;

public class CalculateDomainImpl implements CalculateDomain {
    @Override
    public int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = "[,:]";
        String numbers = input;

        if (input.startsWith("//")) {
            int delimiterEndIdx = input.indexOf("\\n");
            if (delimiterEndIdx == -1) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
            }

            delimiter = Pattern.quote(input.substring(2, delimiterEndIdx));
            numbers = input.substring(delimiterEndIdx + 2); // 숫자 부분만 추출
        }

        String[] tokens = numbers.split(delimiter);
        int sum = 0;

        for (String token : tokens) {
            if (token.isEmpty()) continue;
            int num = Integer.parseInt(token);
            if (num < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + num);
            }

            sum += num;
        }

        return sum;
    }
}