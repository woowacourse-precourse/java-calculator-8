package calculator;

public class DelimiterInfo {

	private final int prefixDelimiterIndex;
	private final int suffixDelimiterIndex;

	public DelimiterInfo(int prefixDelimiterIndex, int suffixDelimiterIndex) {
		this.prefixDelimiterIndex = prefixDelimiterIndex;
		this.suffixDelimiterIndex = suffixDelimiterIndex;
	}

	public boolean isWrongFormat() {
		if (prefixDelimiterIndex > 0) {
			return true;
		}

		if (suffixDelimiterIndex < prefixDelimiterIndex) {
			return true;
		}

		return false;
	}

	public boolean doesNotContainDelimiter() {
		return prefixDelimiterIndex == -1 && suffixDelimiterIndex == -1;
	}

	public boolean containsCustomDelimiter() {
		return prefixDelimiterIndex == 0 && suffixDelimiterIndex > prefixDelimiterIndex;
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
