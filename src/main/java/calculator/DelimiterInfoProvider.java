package calculator;

public class DelimiterInfoProvider {

	private static final String PREFIX = "//";
	private static final String SUFFIX = "\\n";

	public DelimiterInfo provide(String s) {
		int prefixDelimiterIndex = s.indexOf(PREFIX);
		int suffixDelimiterIndex = s.indexOf(SUFFIX);

		return new DelimiterInfo(prefixDelimiterIndex, suffixDelimiterIndex);
	}
}
