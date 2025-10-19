package calculator;

import calculator.action.Runner;
import calculator.io.ConsoleInput;
import calculator.io.ConsoleOutput;

public class Application {
    public static void main(String[] args) {
        ConsoleOutput out = new ConsoleOutput();
        out.println("덧셈할 문자열을 입력해 주세요.");
        ConsoleInput in = new ConsoleInput();
        Runner run = new Runner(in,out);
        run.run();
    }
}
