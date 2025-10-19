package calculator.outputhandler;

public class ConsoleOutputHandler implements OutputHandler {

    public void response(String response) {
        System.out.println(response);
    }
}
