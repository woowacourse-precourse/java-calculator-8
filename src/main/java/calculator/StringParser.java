package calculator;

import java.util.List;

public class StringParser {

	private CustomDelimiterExtractor customDelimiterExtractor = new CustomDelimiterExtractor();
	private NumberExtractor numberExtractor = new NumberExtractor();

	public ParsedResult parse(String s) {
		ExtractedResult extractedResult = customDelimiterExtractor.extract(s);

		List<Integer> numbers = numberExtractor.extract(extractedResult);

		return new ParsedResult(numbers);
	}
}
