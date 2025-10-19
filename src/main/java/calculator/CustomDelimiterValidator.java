package calculator;

import java.util.Arrays;

public class CustomDelimiterValidator {

	public void validate(String s) {
		// 문자열 앞부분에 있는지 커스텀 구분자를 가지고 있는지 확인
		if (doesNotHaveCustomDelimiter(s))
			return;

		if (isCustomDelimiterFormatWrong(s)) {
			throw new IllegalArgumentException("잘못된 형식의 문자열입니다.");
		}

		int prefixDelimiterIndex = s.indexOf("//");
		int suffixDelimiterIndex = s.indexOf("\n");
		String customDelimiter = s.substring(prefixDelimiterIndex, suffixDelimiterIndex);

		// 빈문자열인지 확인하는 기능 (`//\n` 이거나 `// \n` 이면 계산 안됨) : isEmpty()
		if (isEmpty(customDelimiter)) {
			throw new IllegalArgumentException("잘못된 형식의 문자열입니다.");
		}

		// 구분자가 숫자를 포함하는지 판단하는 기능 : containsNumber()
		if (containsNumber(customDelimiter)) {
			throw new IllegalArgumentException("잘못된 형식의 문자열입니다.");
		}

		// 구분자인 콜론이나 쉼표와 같은지 확인하는 기능 : isAlreadyRegistered()
		if (isAlreadyRegistered(customDelimiter)) {
			throw new IllegalArgumentException("잘못된 형식의 문자열입니다.");
		}
	}

	private boolean doesNotHaveCustomDelimiter(String s) {
		int prefixDelimiterIndex = s.indexOf("//");
		int suffixDelimiterIndex = s.indexOf("\n");

		return prefixDelimiterIndex == -1 && suffixDelimiterIndex == -1;
	}

	private boolean isCustomDelimiterFormatWrong(String s) {
		int prefixDelimiterIndex = s.indexOf("//");
		int suffixDelimiterIndex = s.indexOf("\n");

		if (prefixDelimiterIndex > 0) {
			return true;
		}

		if (suffixDelimiterIndex < prefixDelimiterIndex) {
			return true;
		}

		return false;
	}

	private boolean isEmpty(String s) {
		return s.trim().isEmpty();
	}

	private boolean containsNumber(String s) {
		String[] numbers = new String[] {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};
		return Arrays.stream(numbers).anyMatch(s::contains);
	}

	private boolean isAlreadyRegistered(String s) {
		return ":".equals(s) || ",".equals(s);
	}
}
