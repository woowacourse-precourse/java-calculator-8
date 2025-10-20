package calculator;

import java.util.ArrayList;
import java.util.List;

public class StringParser {

    public List<Integer> parse(String input) {
        if (input.isEmpty()) {
            return new ArrayList<>();
        }

        String delimiter = "[,:]";
        String numbers = input;

        // 커스텀 구분자 확인
        if (input.startsWith("//")) {
            int delimiterEnd = input.indexOf("\\n");

            if (delimiterEnd == -1) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
            }

            String customDelimiter = input.substring(2, delimiterEnd);
            numbers = input.substring(delimiterEnd + 2);

            String escapedDelimiter = java.util.regex.Pattern.quote(customDelimiter);
            delimiter = escapedDelimiter + "|,|:";
        }

        String[] numberArray = numbers.split(delimiter, -1);

        List<Integer> result = new ArrayList<>();
        for (int i = 0; i < numberArray.length; i++) {
            String num = numberArray[i];

            // 1. 빈 문자열 체크 (위치에 따라 다른 메시지)
            if (num.isEmpty()) {
                if (i == 0) {
                    throw new IllegalArgumentException("구분자로 시작할 수 없습니다.");
                } else if (i == numberArray.length - 1) {
                    throw new IllegalArgumentException("구분자로 끝날 수 없습니다.");
                } else {
                    throw new IllegalArgumentException("구분자가 연속으로 사용되었습니다.");
                }
            }

            // 2. trim 후 빈 문자열 (공백만 있는 경우)
            String trimmed = num.trim();
            if (trimmed.isEmpty()) {
                throw new IllegalArgumentException("공백만 입력되었습니다.");
            }

            // 3. 숫자 변환
            try {
                int number = Integer.parseInt(trimmed);
                result.add(number);
            } catch (NumberFormatException e) {
                if (trimmed.contains(".")) {
                    throw new IllegalArgumentException("정수가 아닌 소수가 입력되었습니다.");
                }
                throw new IllegalArgumentException("숫자가 아닌 문자가 포함되어 있습니다.");
            }
        }

        return result;
    }
}