package calculator;

public class StringCalculator {
    public static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String[] numbers = split(input);
        int sum = 0;
        for (String number : numbers) {
            int n = toPositiveInt(number);
            sum += n;
        }
        return sum;
    }

    private static String[] split(String input) {
        // 커스텀 구분자 형식: //;\n1;2;3
        if (input.startsWith("//")) {
            String[] parts = input.split("\n", 2);
            String delimiter = parts[0].substring(2);
            return parts[1].split(delimiter);
        }
        // 기본 구분자 (, :)
        return input.split("[,:]");
    }

    private static int toPositiveInt(String number) {
        int n = Integer.parseInt(number);
        if (n < 0) {
            throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
        }
        return n;
    }
}