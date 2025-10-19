package calculator.cli;

public interface OutputView {
    void showExpressionRequest();

    void showResult(int result);

    void showError(String message);
}
