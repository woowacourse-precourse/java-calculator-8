package calculator;

import java.util.Set;

public class CalculatorManager {

	private InputStartWriter inputStartWriter = new InputStartWriter();
	private InputReader inputReader = new InputReader();

	public void start() {
		inputStartWriter.writeStartComment();
		String inputString = inputReader.read();

		CustomDelimiterExtractor customDelimiterExtractor = new CustomDelimiterExtractor();
		Set<String> delimiters = customDelimiterExtractor.extract(inputString);
	}
}
