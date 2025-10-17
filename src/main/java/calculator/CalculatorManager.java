package calculator;

import java.util.List;

public class CalculatorManager {

	private InputStartWriter inputStartWriter = new InputStartWriter();
	private InputReader inputReader = new InputReader();

	public void start() {
		inputStartWriter.writeStartComment();
		String inputString = inputReader.read();

		CustomDelimiterExtractor customDelimiterExtractor = new CustomDelimiterExtractor();
		List<String> delimiters = customDelimiterExtractor.extract(inputString);
	}
}
