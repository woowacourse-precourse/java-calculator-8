package calculator;

public class StringCalculator {

	public int add(String input) {
		if (input == null || input.isEmpty()) {
			return 0;
		}

		int sum = 0;
		int curNum = 0;
		boolean isNegative = false;
		boolean readingNum = false;

		for (int i = 0; i < input.length(); i++) {
			char ch = input.charAt(i);

			if (ch >= '0' && ch <= '9') {
				int digit = ch - '0';
				if (readingNum) {
					curNum = curNum * 10 + digit;
				} else {
					curNum = digit;
					readingNum = true;
				}

				if (isNegative) {
					throw new IllegalArgumentException();
				}

			} else {
				if (ch == '-') {
					isNegative = true;
				} else {
					isNegative = false;
				}

				if (readingNum) {
					sum += curNum;
					curNum = 0;
					readingNum = false;
				}
			}
		}

		if (readingNum) {
			sum += curNum;
		}

		return sum;
	}
}
