package calculator;

import java.util.HashSet;
import java.util.Set;

public class CustomDelimiterExtractor {

	private Set<String> delimiters = Set.of(",", ":");
	private CustomDelimiterValidator customDelimiterValidator = new CustomDelimiterValidator();

	public ExtractedResult extract(String s) {
		int prefixDelimiterIndex = s.indexOf("//");
		int suffixDelimiterIndex = s.indexOf("\\n");

		if (isWrongFormat(prefixDelimiterIndex, suffixDelimiterIndex)) {
			throw new IllegalArgumentException("잘못된 형식의 문자열입니다.");
		}

		String parsedString = "";

		if (doesNotContainDelimiter(prefixDelimiterIndex, suffixDelimiterIndex)) {
			parsedString = s;
			delimiters = new HashSet<>(delimiters);
		} else if (containsCustomDelimiter(prefixDelimiterIndex, suffixDelimiterIndex)) {
			String customDelimiter = s.substring(prefixDelimiterIndex + 2, suffixDelimiterIndex);
			customDelimiterValidator.validate(customDelimiter);

			parsedString = s.substring(suffixDelimiterIndex + 2);
			delimiters = new HashSet<>(delimiters);
			delimiters.add(customDelimiter);
		}

		return new ExtractedResult(parsedString, delimiters);
	}

	private boolean isWrongFormat(int prefixDelimiterIndex, int suffixDelimiterIndex) {
		if (prefixDelimiterIndex > 0) {
			return true;
		}

		if (suffixDelimiterIndex < prefixDelimiterIndex) {
			return true;
		}

		return false;
	}

	private boolean doesNotContainDelimiter(int prefixIndex, int suffixIndex) {
		return prefixIndex == -1 && suffixIndex == -1;
	}

	private static boolean containsCustomDelimiter(int prefixDelimiterIndex, int suffixDelimiterIndex) {
		return prefixDelimiterIndex == 0 && suffixDelimiterIndex > prefixDelimiterIndex;
	}


}
