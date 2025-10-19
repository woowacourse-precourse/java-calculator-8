package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

	// 구분자
	private static final Pattern CUSTOM = Pattern.compile("^//(.)\\n(.*)$");

	//양수 정의
	private static final Pattern POSITIVE_INT = Pattern.compile("^[1-9][0-9]*$");

	public Calculator(){}

	public static int add(String input) {
		if (input == null || input.isEmpty()) return 0;

		// 콘솔에서 "\\n" -> 실제 개행 치환 (수동 테스트 편의)
		input = input.replace("\\n", "\n");

		Matcher m = CUSTOM.matcher(input);

		if (input.startsWith("//") && !m.matches()) {
			throw new IllegalArgumentException("커스텀 구분자는 1글자여야 합니다.");
		}

		String[] tokens;
		if (m.matches()) {
			String delimiter = Pattern.quote(m.group(1));
			String numbers = m.group(2);
			tokens = splitOrThrow(numbers, delimiter);
		} else {
			tokens = splitOrThrow(input, "[,:]");
		}

		long sum = 0;
		for (String t : tokens) {
			if (!POSITIVE_INT.matcher(t).matches()) {
				throw new IllegalArgumentException("양수만 입력 가능합니다.");
			}
			sum += Integer.parseInt(t);
		}
		return (int) sum;
	}

	//문자열 분리
	private static String[] splitOrThrow(String s, String regex) {
		String[] arr = s.split(regex, -1);
		if (arr.length == 0) {
			throw new IllegalArgumentException("유효하지 않은 입력입니다.");
		}
		for (String a : arr) {
			if (a.isEmpty()) {
				throw new IllegalArgumentException("구분자 사용이 올바르지 않습니다.");
			}
		}
		return arr;
	}

}
