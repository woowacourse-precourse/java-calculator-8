package calculator.io;

public class ConsoleOutputView implements OutputView {
    @Override
    public void println(String text) {
        System.out.println(text);
    }
}
