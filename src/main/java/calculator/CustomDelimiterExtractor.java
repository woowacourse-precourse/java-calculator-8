package calculator;

import java.util.Set;

public class CustomDelimiterExtractor {

	private Set<String> delimiters = Set.of(",", ":");
	private CustomDelimiterValidator customDelimiterValidator = new CustomDelimiterValidator();

	public Set<String> extract(String s) {
		customDelimiterValidator.validate(s);

		int prefixDelimiterIndex = s.indexOf("//");
		int suffixDelimiterIndex = s.indexOf("\n");
		String customDelimiter = s.substring(prefixDelimiterIndex, suffixDelimiterIndex);

		delimiters.add(customDelimiter);

		return delimiters;
	}


}
