package io;

public class ConsoleOutputHandler implements OutputHandler {
    @Override
    public void showStartMessage() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
    }

    @Override
    public void showResult(String result) {
        System.out.println("결과 : " + result);
    }

    @Override
    public void showErrorMessage(String message) {
        System.out.println("에러 : " + message);
    }
}
