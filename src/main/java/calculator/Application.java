package calculator;

public class Application {
    public static void main(String[] args) {

        InputStartWriter inputStartWriter = new InputStartWriter();
        inputStartWriter.writeStartComment();

        InputReader inputReader = new InputReader();
        String inputString = inputReader.read();

    }
}
