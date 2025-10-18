package calculator;

public class StringAddCalculator {
    public int calculate(InputExpression expression) {
        Delimiters delimiters = new Delimiters();
        if (expression.startsWithCustomDelimiterSyntax()) {
            String header = expression.extractCustomHeader();
            addDelimiters(header, delimiters);
        }

        // 계산이 필요한 문자열을 호출
        String body = expression.extractBody();
        if (body.isEmpty()) return 0;
        // 구분자를 기준으로 분할
        String[] tokens = body.split(delimiters.toRegexClass());
        int sum = 0;
        for (String token : tokens) {
            sum += checkToken(token);
        }
        return sum;
    }

    // 연속된 구분자가 입력된것인지 아닌지 체크
    private int checkToken(String token) {
        if (token.isEmpty()) {
            throw new IllegalArgumentException("구분자 다음에 또 다른 구분자가 올 수 없습니다.");
        }
        int value = parsePositiveInt(token);
        return value;
    }

    // 커스텀 구분자 추가
    private void addDelimiters(String header, Delimiters delimiters) {
        for (int i = 0; i < header.length(); i++) {
            delimiters.add(header.charAt(i));
        }
    }

    // 적합한 양수인지 판단(정수)
    private int parsePositiveInt(String token) {
        int value;
        try {
            value = Integer.parseInt(token);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("정수가 아닌 값이 포함되어 있습니다.");
        }
        if (value < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다.");
        }
        return value;
    }
}


