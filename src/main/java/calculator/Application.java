package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
	public static void main(String[] args) {
		System.out.println("덧셈할 문자열을 입력해 주세요.");
		String input = Console.readLine();
		// Normalize literal "\n" sequences to actual newlines for test inputs
		if (input != null) {
			input = input.replace("\\n", "\n");
		}
		int result = add(input);
		System.out.println("결과 : " + result);
	}

	private static int add(String input) {
		if (input == null || input.isBlank()) {
			return 0;
		}

		String delimitersRegex = ",|:"; // default delimiters

		if (input.startsWith("//")) {
			int newlineIndex = input.indexOf('\n');
			if (newlineIndex < 0) {
				throw new IllegalArgumentException("잘못된 커스텀 구분자 형식");
			}
			String customDelimiter = input.substring(2, newlineIndex);
			if (customDelimiter.isEmpty()) {
				throw new IllegalArgumentException("빈 커스텀 구분자");
			}
			// Escape regex special chars in custom delimiter
			String escaped = java.util.regex.Pattern.quote(customDelimiter);
			delimitersRegex = escaped;
			input = input.substring(newlineIndex + 1);
		}

		String[] tokens = input.split(delimitersRegex);
		int sum = 0;
		for (String token : tokens) {
			if (token.isBlank()) {
				continue; // treat empty between delimiters as skip
			}
			int value = parsePositiveInt(token);
			sum += value;
		}
		return sum;
	}

	private static int parsePositiveInt(String token) {
		try {
			int value = Integer.parseInt(token);
			if (value < 0) {
				throw new IllegalArgumentException("음수는 허용되지 않습니다");
			}
			return value;
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("숫자 이외의 값 포함");
		}
	}
}
