package calculator;

import java.util.List;
import java.util.Set;

public class StringParser {

	private CustomDelimiterExtractor customDelimiterExtractor = new CustomDelimiterExtractor();
	private NumberExtractor numberExtractor = new NumberExtractor();

	public ParsedResult parse(String inputString) {
		Set<String> delimiters = customDelimiterExtractor.extract(inputString);

		List<Integer> numbers = numberExtractor.extract(inputString, delimiters);

		return null;
	}
}
