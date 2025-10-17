package calculator;

import java.util.regex.Pattern;

public class StringAddCalculator {

    private static final String DEFAULT_DELIMITERS = "[,:]";

    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_CLOSER = "\\n";

    public static int add(String input) {
        if (input == null) {
            throw new IllegalArgumentException("문자열은 반드시 입력해야합니다.");
        }

        if (input.isEmpty()) {
            return 0;
        }

        DelimiterSpec spec = parseDelimiter(input);

        String[] tokens = spec.numbers.split(spec.regex);
        int sum = 0;
        for (String token : tokens) {
            if (token.isEmpty()) continue;
            sum += Integer.parseInt(token);
        }

        return sum;
    }

    private static DelimiterSpec parseDelimiter(String input) {
        if (!input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            return new DelimiterSpec(DEFAULT_DELIMITERS, input);
        }

        int customDelimCloserIndex = input.indexOf(CUSTOM_DELIMITER_CLOSER);
        if (customDelimCloserIndex < 0) {
            throw new IllegalArgumentException("커스텀 구분자 형식 오류: 리터럴 \\n 누락");
        }

        String delimiterPart = input.substring(CUSTOM_DELIMITER_PREFIX.length(), customDelimCloserIndex);

        if (delimiterPart.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 반드시 1문자여야 합니다.");
        }

        char delimiter = delimiterPart.charAt(0);
        if(Character.isDigit(delimiter)) {
            throw new IllegalArgumentException("숫자는 커스텀 구분자로 활용할 수 없습니다: " + delimiter);
        }

        String regex = Pattern.quote(String.valueOf(delimiter));
        String numbers = input.substring(customDelimCloserIndex + CUSTOM_DELIMITER_CLOSER.length());

        return new DelimiterSpec(regex, numbers);
    }

    private record DelimiterSpec(String regex, String numbers) {}
}
