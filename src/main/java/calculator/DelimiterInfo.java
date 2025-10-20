package calculator;

public class DelimiterInfo {

	private final int prefixDelimiterIndex;
	private final int suffixDelimiterIndex;

	public DelimiterInfo(int prefixDelimiterIndex, int suffixDelimiterIndex) {
		this.prefixDelimiterIndex = prefixDelimiterIndex;
		this.suffixDelimiterIndex = suffixDelimiterIndex;
	}

	public int getNumberIndex() {
		return getSuffixDelimiterIndex() + 2;
	}

	public int getDelimiterStartIndex() {
		return getPrefixDelimiterIndex() + 2;
	}

	public int getDelimiterEndIndex() {
		return getSuffixDelimiterIndex();
	}

	public int getPrefixDelimiterIndex() {
		return prefixDelimiterIndex;
	}

	public int getSuffixDelimiterIndex() {
		return suffixDelimiterIndex;
	}
}
