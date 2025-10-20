package calculator.io;

public class ConsoleOutputHandler implements OutputHandler {

    @Override
    public void showCaculatorStart() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
    }

    @Override
    public void showZeroResult() {
        System.out.println("결과 : 0");
    }

    @Override
    public void showCalculatorResult(int result){
        System.out.println("결과 : " + result);
    }
}
