package calculator;

import java.util.List;

public class CustomDelimiterExtractor {

	private List<String> delimiters = List.of(",", ":");
	private CustomDelimiterValidator customDelimiterValidator = new CustomDelimiterValidator();

	public List<String> extract(String s) {
		if (customDelimiterValidator.validate(s)) {
			String customDelimiter = s.substring(2, 3);
			delimiters.add(customDelimiter);
		}
		return delimiters;
	}


}
