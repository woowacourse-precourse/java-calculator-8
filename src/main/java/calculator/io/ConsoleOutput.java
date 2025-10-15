package calculator.io;

public class ConsoleOutput implements Output {
    @Override
    public void println(String text) {
        System.out.println(text);
    }
}
