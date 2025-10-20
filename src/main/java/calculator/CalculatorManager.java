package calculator;


public class CalculatorManager {

	private final InputStartWriter inputStartWriter = new InputStartWriter();
	private final InputReader inputReader = new InputReader();
	private final StringParser stringParser = new StringParser();
	private final Calculator calculator = new Calculator();
	private final OutputWriter outputWriter = new OutputWriter();

	public void start() {
		inputStartWriter.writeStartComment();
		String inputString = inputReader.read();

		ParsedResult parsedResult = stringParser.parse(inputString);

		int result = calculator.execute(parsedResult);

		outputWriter.write(result);

	}
}
