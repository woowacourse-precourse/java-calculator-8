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
            int number = Integer.parseInt(token);
            total += number;
        }

        return total;
    }

}