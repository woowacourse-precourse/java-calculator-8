package calculator;

public class CalculatorManager {

	private InputStartWriter inputStartWriter = new InputStartWriter();
	private InputReader inputReader = new InputReader();

	public void start() {
		inputStartWriter.writeStartComment();
		String inputString = inputReader.read();
	}
}
