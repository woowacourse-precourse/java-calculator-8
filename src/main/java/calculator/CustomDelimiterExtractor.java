package calculator;

public class CustomDelimiterExtractor {

	private final CustomDelimiterValidator customDelimiterValidator = new CustomDelimiterValidator();
	private final DelimiterInfoProvider delimiterInfoProvider = new DelimiterInfoProvider();

	public ExtractedResult extract(String s) {
		DelimiterInfo delimiterInfo = delimiterInfoProvider.provide(s);

		if (delimiterInfo.isWrongFormat()) {
			throw new IllegalArgumentException("잘못된 형식의 문자열입니다.");
		}

		String parsedString = "";
		ExtractedResult result = null;

		if (delimiterInfo.doesNotContainDelimiter()) {
			parsedString = s;
			result = ExtractedResult.of(parsedString);
		} else if (delimiterInfo.containsCustomDelimiter()) {
			String customDelimiter = extractDelimiter(s, delimiterInfo);
			customDelimiterValidator.validate(customDelimiter);

			parsedString = extractNumbers(s, delimiterInfo);
			result = ExtractedResult.of(parsedString, customDelimiter);
		}

		return result;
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
