package calculator;

public class Application {
    public static void main(String[] args) {
        ConsoleView consoleView = new ConsoleView();

        String readLine = consoleView.readLine();

        var parsed = new HeaderParser().parse(readLine);
        int result = new Calculator().sum(parsed);

        consoleView.printResult(result);
    }
}
