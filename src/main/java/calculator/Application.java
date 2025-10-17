package calculator;

import calculator.action.Runner;
import calculator.io.ConsoleInput;
import calculator.io.ConsoleOutput;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        ConsoleInput in = new ConsoleInput();
        ConsoleOutput out = new ConsoleOutput();
        Runner run = new Runner(in,out);
        run.run();
    }
}
