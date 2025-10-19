package calculator;

import calculator.domain.controller.ConsoleController;
import calculator.domain.service.StringCalculatorService;
import calculator.global.io.ConsoleReader;
import calculator.global.io.ConsoleWriter;

public class Application {
    public static void main(String[] args) {
        ConsoleReader reader = new ConsoleReader();
        ConsoleWriter writer = new ConsoleWriter();
        StringCalculatorService service = new StringCalculatorService();
        ConsoleController controller = new ConsoleController(reader, writer,service);

        controller.run();
    }
}
