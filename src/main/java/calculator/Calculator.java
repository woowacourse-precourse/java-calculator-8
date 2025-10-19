package calculator;

import java.util.regex.Pattern;

public class Calculator {

	// 구분자
	private static final Pattern CUSTOM = Pattern.compile("^//(.)\\n(.*)$");

	//양수 정의
	private static final Pattern POSITIVE_INT = Pattern.compile("^[1-9][0-9]*$");

	public Calculator(){}

	public static int add(String input){

		// 빈 문자열
		if (input == null || input.isEmpty()) {
			return 0;
		}

	}

}
