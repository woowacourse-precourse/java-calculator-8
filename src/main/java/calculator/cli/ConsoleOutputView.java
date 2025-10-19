package calculator.cli;

public class ConsoleOutputView implements OutputView {
  @Override
  public void showExpressionRequest() {
    System.out.println("덧셈할 문자열을 입력해 주세요.");
  }

  @Override
  public void showResult(int result) {
    System.out.println("결과 : " + result);
  }

  @Override
  public void showError(String message) {
    System.out.println("잘못된 입력: " + message);
  }
}
