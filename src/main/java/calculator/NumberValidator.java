package calculator;


public class NumberValidator {

	public void validate(String numberString, String delimiterRegex) {
		String[] splitNumbers = numberString.split(delimiterRegex);
		for (String splitNumber : splitNumbers) {
			if (splitNumber.isEmpty()) {
				continue;
			}
			try {
				int number = Integer.parseInt(splitNumber);
				if (number < 0) {
					throw new IllegalArgumentException("숫자 추출 중 예외 발생. 음수인 숫자 : " + number);
				}
			} catch (NumberFormatException e) {
				throw new IllegalArgumentException("숫자 추출 중 예외 발생. 정수 범위를 벗어났거나 숫자가 아님 : " + splitNumber);
			}
		}
	}
}
