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
                throw new IllegalArgumentException("잘못된 형식입니다.");
            }

            String customDelimiter = input.substring(2, delimiterEnd);
            numbers = input.substring(delimiterEnd + 2);

            String escapedDelimiter = java.util.regex.Pattern.quote(customDelimiter);
            delimiter = escapedDelimiter + "|,|:";
        }

        String[] numberArray = numbers.split(delimiter);

        // 문자열을 숫자로 변환
        List<Integer> result = new ArrayList<>();
        for (String num : numberArray) {
            result.add(Integer.parseInt(num));
        }

        return result;
    }
}