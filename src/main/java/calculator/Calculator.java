package calculator;

public class Calculator {
    
    public static int calculate(String input) {
        if (input == null || input.isEmpty()) {
            return 0;
        }

        String delimiter = "[,:]";
        String numbers = input;

        // 커스텀 구분자 처리
        if (input.startsWith("//")) {
            int newlineIndex = input.indexOf("\\n");
            delimiter = input.substring(2, newlineIndex);
            numbers = input.substring(newlineIndex + 2);
        }

        String[] parts = numbers.split(delimiter);
        int sum = 0;

        for (String part : parts) {
            int num = Integer.parseInt(part);
            sum += num;
        }

        return sum;
    }
}
