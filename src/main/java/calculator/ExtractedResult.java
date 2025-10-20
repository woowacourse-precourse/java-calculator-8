package calculator;

import java.util.HashSet;
import java.util.Set;

public class ExtractedResult {

	private static final Set<String> basicDelimiters = Set.of(",", ":");

	private final String numberString;
	private final Set<String> delimiters;

	private ExtractedResult(String numberString, Set<String> delimiters) {
		this.numberString = numberString;
		this.delimiters = delimiters;
	}

	public static ExtractedResult of(String numberString) {
		return new ExtractedResult(numberString, new HashSet<>(basicDelimiters));
	}

	public static ExtractedResult of(String numberString, String customDelimiter) {
		Set<String> addedDelimiters = new HashSet<>(basicDelimiters);
		addedDelimiters.add(customDelimiter);
		return new ExtractedResult(numberString, addedDelimiters);
	}

	public String getNumberString() {
		return numberString;
	}

	public Set<String> getDelimiters() {
		return delimiters;
	}
}
