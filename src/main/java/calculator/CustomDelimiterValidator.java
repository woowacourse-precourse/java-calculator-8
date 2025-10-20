package calculator;

import java.util.Arrays;

public class CustomDelimiterValidator {

	public void validate(String customDelimiter) {
		if (isEmpty(customDelimiter)) {
			throw new IllegalArgumentException("잘못된 형식의 문자열입니다.");
		}

		if (containsKorean(customDelimiter)) {
			throw new IllegalArgumentException("잘못된 형식의 문자열입니다.");
		}

		if (containsNumber(customDelimiter)) {
			throw new IllegalArgumentException("잘못된 형식의 문자열입니다.");
		}

		if (isAlreadyRegistered(customDelimiter)) {
			throw new IllegalArgumentException("잘못된 형식의 문자열입니다.");
		}
	}

	private boolean isEmpty(String s) {
		return s.trim().isEmpty();
	}

	private static boolean containsKorean(String s) {
		return s.matches(".*[ㄱ-ㅎㅏ-ㅣ가-힣]+.*");
	}

	private boolean containsNumber(String s) {
		String[] numbers = new String[] {"0", "1", "2", "3", "4", "5", "6", "7", "8", "9"};
		return Arrays.stream(numbers).anyMatch(s::contains);
	}

	private boolean isAlreadyRegistered(String s) {
		return ":".equals(s) || ",".equals(s);
	}
}
