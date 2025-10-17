package calculator;

import java.util.Set;

public class CustomDelimiterExtractor {

	private Set<String> delimiters = Set.of(",", ":");
	private CustomDelimiterValidator customDelimiterValidator = new CustomDelimiterValidator();

	public Set<String> extract(String s) {
		customDelimiterValidator.validate(s);

		String customDelimiter = s.substring(2, 3);
		delimiters.add(customDelimiter);

		return delimiters;
	}


}
