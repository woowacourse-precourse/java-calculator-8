package calculator;

import java.util.HashSet;
import java.util.Set;

public class CustomDelimiterExtractor {

	private Set<String> delimiters = Set.of(",", ":");
	private CustomDelimiterValidator customDelimiterValidator = new CustomDelimiterValidator();
	private DelimiterInfoProvider delimiterInfoProvider = new DelimiterInfoProvider();

	public ExtractedResult extract(String s) {
		DelimiterInfo delimiterInfo = delimiterInfoProvider.provide(s);

		if (isWrongFormat(delimiterInfo)) {
			throw new IllegalArgumentException("잘못된 형식의 문자열입니다.");
		}

		String parsedString = "";

		if (doesNotContainDelimiter(delimiterInfo)) {
			parsedString = s;
			delimiters = new HashSet<>(delimiters);
		} else if (containsCustomDelimiter(delimiterInfo)) {
			String customDelimiter = extractDelimiter(s, delimiterInfo);
			customDelimiterValidator.validate(customDelimiter);

			parsedString = extractNumbers(s, delimiterInfo);
			delimiters = new HashSet<>(delimiters);
			delimiters.add(customDelimiter);
		}

		return new ExtractedResult(parsedString, delimiters);
	}

	private boolean isWrongFormat(DelimiterInfo delimiterInfo) {
		int prefixDelimiterIndex = delimiterInfo.getPrefixDelimiterIndex();
		int suffixDelimiterIndex = delimiterInfo.getSuffixDelimiterIndex();

		if (prefixDelimiterIndex > 0) {
			return true;
		}

		if (suffixDelimiterIndex < prefixDelimiterIndex) {
			return true;
		}

		return false;
	}

	private boolean doesNotContainDelimiter(DelimiterInfo delimiterInfo) {
		int prefixDelimiterIndex = delimiterInfo.getPrefixDelimiterIndex();
		int suffixDelimiterIndex = delimiterInfo.getSuffixDelimiterIndex();
		return prefixDelimiterIndex == -1 && suffixDelimiterIndex == -1;
	}

	private static boolean containsCustomDelimiter(DelimiterInfo delimiterInfo) {
		int prefixDelimiterIndex = delimiterInfo.getPrefixDelimiterIndex();
		int suffixDelimiterIndex = delimiterInfo.getSuffixDelimiterIndex();
		return prefixDelimiterIndex == 0 && suffixDelimiterIndex > prefixDelimiterIndex;
	}

	private String extractDelimiter(String s, DelimiterInfo delimiterInfo) {
		int delimiterStartIndex = delimiterInfo.getDelimiterStartIndex();
		int delimiterEndIndex = delimiterInfo.getDelimiterEndIndex();
		return s.substring(delimiterStartIndex, delimiterEndIndex);
	}

	private String extractNumbers(String s, DelimiterInfo delimiterInfo) {
		int numberStartIndex = delimiterInfo.getNumberIndex();
		return s.substring(numberStartIndex);
	}


}
