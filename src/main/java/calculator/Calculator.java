package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {

    public static class Parsed {
        final String numbers;
        final String delimiter;

        public Parsed(String numbers, String delimiter) {
            this.numbers = numbers;
            this.delimiter = delimiter;
        }
    }

    public static int calculate(String input) {
        Parsed p = delimiter_processing(input);
        return sum(p.numbers, p.delimiter);
    }


    static Parsed delimiter_processing(String input) {
        if (input == null || input.isEmpty()) {
            return new Parsed("", "[,:]");
        }

        String numbers = input;
        String delimiter = "[,:]"; // "^[]$ -> 문자열의 시작과 끝을 의미하는 앵커라 사용X

        if (numbers.startsWith("//")) {
            Matcher matcher = Pattern.compile("^//(.+?)(?:\\R|\\\\n)(.*)$").matcher(numbers);
            // (.*) -> 임의의 문자 0개 이상, 앞은 커스텀, 뒤는 숫자

            if (!matcher.matches()) {
                throw new IllegalArgumentException(); // 형식이 틀림
            }

            String custom = matcher.group(1);
            numbers = matcher.group(2);

            if (custom.isEmpty() || custom.length() != 1) {
                throw new IllegalArgumentException();
            }

            delimiter = "[,:]|" + Pattern.quote(custom);
        }
        return new Parsed(numbers, delimiter);
    }

    public static int sum(String numbers, String delimiter) {
        if (numbers.isEmpty()) {
            return 0;
        }

        String[] parts = numbers.split(delimiter);

        int total = 0;
        for (String part : parts) {
            if (part.isEmpty()) {
                throw new IllegalArgumentException(); // 빈공간
            }

            int n;
            try {
                n = Integer.parseInt(part);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException(); // 숫자가 아닌 값
            }

            if (n < 0) {
                throw new IllegalArgumentException(); // 음수X
            }
            total += n;
        }
        return total;
    }
}
