package calculator;


public class CalculatorManager {

	private InputStartWriter inputStartWriter = new InputStartWriter();
	private InputReader inputReader = new InputReader();
	private StringParser stringParser = new StringParser();
	private Calculator calculator = new Calculator();
	private OutputWriter outputWriter = new OutputWriter();

	public void start() {
		inputStartWriter.writeStartComment();
		String inputString = inputReader.read();

		try {
			ParsedResult parsedResult = stringParser.parse(inputString);

			int result = calculator.execute(parsedResult);

			outputWriter.write(result);
		} catch (IllegalArgumentException e) {
			System.out.println("오류 발생 : " + e.getMessage());
		}
	}
}
