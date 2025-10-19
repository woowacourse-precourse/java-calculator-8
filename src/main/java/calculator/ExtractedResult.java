package calculator;

import java.util.Set;

public class ExtractedResult {
	private String numberString;
	private Set<String> delimiters;

	public ExtractedResult(String numberString, Set<String> delimiters) {
		this.numberString = numberString;
		this.delimiters = delimiters;
	}
}
