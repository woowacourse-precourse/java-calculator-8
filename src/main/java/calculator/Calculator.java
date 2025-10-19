package calculator;

public class Calculator {
    private final DelimiterExtractor delimiterExtractor = new DelimiterExtractor();

    public int add(String text) {

        // 구분자 추출
        String regex = delimiterExtractor.extractDelimiterRegex(text);

        // 숫자 문자열 추출
        String numbersText = delimiterExtractor.extractNumbersText(text);

        // 숫자로 분리
        String[] numberTokens = numbersText.split(regex);

        return sum(numberTokens);
    }

    private int sum(String[] numberTokens) {
        int total = 0;

        for (String token : numberTokens) {
            if (token.isEmpty()) continue;
            int number = parsePositiveInt(token);
            total += number;
        }

        return total;
    }

    // 문자열을 양의 정수로 변환하고, 음수나 숫자가 아닌 값에 대해 예외 처리
    private int parsePositiveInt(String token) {
        try {
            int number = Integer.parseInt(token);
            if (number < 0) {
                throw new IllegalArgumentException("음수는 입력할 수 없습니다: " + number);
            }
            return number;
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("유효하지 않은 숫자 형식입니다: " + token);
        }
    }

}