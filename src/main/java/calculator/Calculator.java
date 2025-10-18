package calculator;

import java.util.regex.Pattern;

public class Calculator {
    private String input;
    private String separator = "[,:]";

    public Calculator(String input) {
        this.input = input;
    }

    public int add() {
        if (input.isEmpty()) return 0;

        // 커스텀 구분자 형식 확인
        if (input.startsWith("//") && !input.contains("\\n")) {
            throw new IllegalArgumentException("잘못된 구분자 형식");
        }

        if (input.startsWith("//")) {
            int index = input.indexOf("\\n");
            this.separator = Pattern.quote(input.substring(2, index));
            this.input = input.substring(index + 2);
        }

        String[] numbers = input.split(separator);
        return calculateSum(numbers);
    }

    private int calculateSum(String[] numbers) {
        int sum = 0;
        for (String number : numbers) {
            if (number.isEmpty()) continue;

            for(char c : number.toCharArray()) {
                if (c < '0' || c > '9') {
                    throw new IllegalArgumentException("잘못된 숫자 형식 " + number);
                }
            }

            int parsedNumber = Integer.parseInt(number);
            if (parsedNumber < 0) {
                throw new IllegalArgumentException("음수 불가능 " + parsedNumber);
            }

            sum += parsedNumber;
        }
        return sum;
    }
}
