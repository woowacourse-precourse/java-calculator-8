package calculator.view;

public interface MessageFormatter {
    String promptForExpression();
    String formatResult(int sum);
}