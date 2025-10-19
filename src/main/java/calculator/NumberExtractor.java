package calculator;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class NumberExtractor {

	private NumberValidator numberValidator = new NumberValidator();

	public List<Integer> extract(ExtractedResult extractedResult) {
		String numberString = extractedResult.getNumberString();
		Set<String> delimiters = extractedResult.getDelimiters();

		String delimiterRegex = makeDelimiterRegex(delimiters);

		numberValidator.validate(numberString, delimiterRegex);

		return splitNumbers(numberString, delimiterRegex);
	}

	private String makeDelimiterRegex(Set<String> delimiters) {
		String joinedDelimiters = delimiters.stream()
			.sorted(Comparator.reverseOrder())
			.map(delimiter -> "|".equals(delimiter) ? "\\" + delimiter : delimiter)
			.collect(Collectors.joining("|"));

		return "(" + joinedDelimiters + ")";
	}

	private static List<Integer> splitNumbers(String numberString, String delimiterRegex) {
		return Arrays.stream(numberString.split(delimiterRegex))
			.map(s -> s.isEmpty() ? 0 : Integer.parseInt(s))
			.toList();
	}
}
