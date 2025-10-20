package calculator.domain;

import java.util.regex.Pattern;

public class CalculateDomainImpl implements CalculateDomain {
    /**
     * 입력된 문자열에서 숫자를 추출하여 합계를 계산한다.
     *
     * @param text 구분자와 양의 정수로 구성된 문자열
     * @return 문자열에 포함된 모든 숫자의 합
     */
    @Override
    public int calculate(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }

        String delimiter = "[,:]";
        String numbers = text;

        if (text.startsWith("//")) {
            int delimiterEndIdx = text.indexOf("\\n");
            if (delimiterEndIdx == -1) {
                throw new IllegalArgumentException("잘못된 커스텀 구분자 형식입니다.");
            }

            delimiter = Pattern.quote(text.substring(2, delimiterEndIdx));
            numbers = text.substring(delimiterEndIdx + 2);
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