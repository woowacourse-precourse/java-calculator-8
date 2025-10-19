package calculator;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class StringAddCalculator {
	private static final Set<String> DEFAULT_DELIMITERS = Set.of(",", ":");
	private final Set<String> delimiters = new LinkedHashSet<>();

	public StringAddCalculator() {
		resetDelimiters();
	}

	private void resetDelimiters() {
		delimiters.clear();
		delimiters.addAll(DEFAULT_DELIMITERS);
	}

	public int add(String input) {
		if (input == null || input.isBlank()) {
			return 0;
		}

		resetDelimiters();

		// register
		String parsedInput = parseAndRegister(input);

		List<Integer> numbers = extractNumbers(parsedInput);

		return numbers.stream().mapToInt(Integer::intValue).sum();
	}

	private String parseAndRegister(String input) {
		final String prefix = "//";
		if (!input.startsWith(prefix)) {
			return input;
		}

		String remaining = input;

		while (remaining.startsWith(prefix)) {
			int start = prefix.length();
			int newline = remaining.indexOf("\\n", start);

			if (newline == -1) {
				throw new IllegalArgumentException("커스텀 구분자 선언은 '\\n'으로 끝나야 합니다: " + input);
			}

			String delimiterPart = remaining.substring(start, newline);
			for (int i = 0; i < delimiterPart.length(); i++) {
				String delimiter = String.valueOf(delimiterPart.charAt(i));
				registerDelimiter(delimiter);
			}

			remaining = remaining.substring(newline + 2);

			// "//;\nq//q\n1;2" 와 같이 \n 다음에 등록되지 않은 문자가 나온 케이스
			if (!remaining.isEmpty() && !remaining.startsWith(prefix) && !isRegisteredDelimiterOrDigit(remaining.charAt(0))) {
				throw new IllegalArgumentException("등록되지 않은 문자가 발견되었습니다: " + remaining.charAt(0));
			}
		}

		return remaining;
	}

	private boolean isRegisteredDelimiterOrDigit(char c) {
		String str = String.valueOf(c);
		return delimiters.contains(str) || Character.isDigit(c);
	}

	private void registerDelimiter(String delimiter) {
		if (delimiter == null || delimiter.isEmpty()) {
			throw new IllegalArgumentException("구분자는 비어 있을 수 없습니다: " + delimiter);
		}
		delimiters.add(delimiter);
	}

	private List<Integer> extractNumbers(String input) {
		if (input.isBlank()) {
			return List.of();
		}

		String splitRegex = buildSplitRegex(delimiters);

		String[] tokens = input.split(splitRegex, -1);
		List<Integer> numbers = new ArrayList<>(tokens.length);

		for (String token : tokens) {
			if (token.isBlank()) continue;
			int value = parsePositiveInt(token);
			numbers.add(value);
		}
		return numbers;
	}

	private int parsePositiveInt(String token) {
		int value;
		try {
			value = Integer.parseInt(token);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("숫자 형식이 아닙니다: " + token);
		}

		if (value < 0) {
			throw new IllegalArgumentException("음수는 허용되지 않습니다: " + token);
		}
		return value;
	}

	private String buildSplitRegex(Set<String> delimiters) {
		return delimiters.stream()
			.map(Pattern::quote)
			.collect(Collectors.joining("|", "(", ")"));
	}
}
