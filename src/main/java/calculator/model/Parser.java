package calculator.model;

public class Parser {

    private static final String DEFAULT_DELIMITERS = ",:";
    private static final String CUSTOM_DELIMITER_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_SUFFIX = "\\n";
    private static final String REGEX_ESCAPE_TARGET_PATTERN = "([\\^\\[\\]\\-\\\\])";
    private static final String REGEX_REPLACEMENT = "\\\\$1";

    public int[] parse(String input) {
        // 빈 문자열("")을 입력받으면 빈 배열을 반환
        if (input.isEmpty()) {
            return new int[0];
        }

        String delimiters = DEFAULT_DELIMITERS;
        String numbersPart = input;

        // 커스텀 구분자 지정 시
        if (input.startsWith(CUSTOM_DELIMITER_PREFIX)) {
            String[] result = extractCustomDelimiter(input);
            delimiters += result[0];
            numbersPart = result[1];
        }

        delimiters = "[" + delimiters + "]";

        return extractNumbers(numbersPart, delimiters);
    }

    // 입력의 //{커스텀 구분자}\n 부분에서 커스텀 구분자를 추출
    private String[] extractCustomDelimiter(String input) {
        int delimiterEndIndex = input.indexOf(CUSTOM_DELIMITER_SUFFIX);
        if (delimiterEndIndex == -1) {
            throw new IllegalArgumentException("커스텀 구분자는 '//'와 '\\n' 사이에 지정해야 합니다.");
        }

        String customDelimiter = input.substring(CUSTOM_DELIMITER_PREFIX.length(), delimiterEndIndex);
        if (customDelimiter.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 1개의 문자만 가능합니다.");
        }

        String delimiters = escapeSpecialCharacter(customDelimiter);
        String numbersPart = input.substring(delimiterEndIndex + CUSTOM_DELIMITER_SUFFIX.length());

        return new String[]{delimiters, numbersPart};
    }

    // 특수문자 ^[]-\의 경우, \\{문자} 형태로 반환
    private String escapeSpecialCharacter(String input) {
        return input.replaceAll(REGEX_ESCAPE_TARGET_PATTERN, REGEX_REPLACEMENT);
    }

    // 정규 표현식을 사용하여 문자열에서 숫자를 추출 & 정수로 변환
    private int[] extractNumbers(String numbersPart, String delimiters) {
        String[] parts = numbersPart.split(delimiters);
        int[] numbers = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            numbers[i] = Integer.parseInt(parts[i]);
        }

        return numbers;
    }
}
