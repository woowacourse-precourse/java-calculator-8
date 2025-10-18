package calculator;

import calculator.io.Input;
import calculator.io.Output;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Input input = new Input();
        Output output = new Output();
        AppController controller = new AppController(input, output);
        controller.run();
    }
}
