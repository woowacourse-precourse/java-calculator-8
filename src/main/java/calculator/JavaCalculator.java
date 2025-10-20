package calculator;

import java.util.regex.Pattern;

public class JavaCalculator {
    public int add(String input) {
        if (input == null || input.trim().isEmpty()) {
            return 0;
        }
        String[] numbers;
        String inputNumbers = input;

        if (inputNumbers.startsWith("//")) {
            inputNumbers = inputNumbers.replace("\\n", "\n");
            int findN = inputNumbers.indexOf('\n');

            if (findN == -1) {
                throw new IllegalArgumentException("'\\n'이 없음");
            }
            String custom = inputNumbers.substring(2, findN).trim();
            if (custom.isEmpty()){
                throw new IllegalArgumentException("커스텀 구분자는 비어있을 수 없음");
            }

            inputNumbers = inputNumbers.substring(findN + 1);
            numbers = inputNumbers.split(Pattern.quote(custom));
        }
        else {
            numbers = inputNumbers.split(",|:");
        }

        int sum = 0;
        for (String numStr : numbers) {
            if (!numStr.trim().isEmpty()) {
                try {
                    int number = Integer.parseInt(numStr.trim());
                    if (number < 0) {
                        throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
                    }
                    sum += number;
                } catch (NumberFormatException e) {
                    throw new IllegalArgumentException("입력값에 문자 포함");
                }
            }
        }
        return sum;
    }
}
