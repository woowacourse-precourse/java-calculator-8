package calculator.view;

public final class KoreanMessageFormatter implements MessageFormatter {
    @Override public String promptForExpression() {
        return "덧셈할 문자열을 입력해 주세요.";
    }
    @Override public String formatResult(int sum) {
        return "결과 : " + sum;
    }
}