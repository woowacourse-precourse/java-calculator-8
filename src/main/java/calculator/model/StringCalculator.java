package calculator.model;

public class StringCalculator {

    public int add(String input) {
        if (input == null || input.isEmpty())
            return 0;

        input = input.replace("\\n", "\n");

        String seperator = "[,:]";

        if (input.startsWith("//")) {
            int seperatorIndex = input.indexOf("\n");
            if (seperatorIndex == -1) {
                throw new IllegalArgumentException("문자열은 null일 수 없습니다.");
            }
            seperator = input.substring(2, seperatorIndex);
            input = input.substring(seperatorIndex + 1);
        }

        String[] numbers = input.split(seperator);
        int sum = 0;
        for (String number : numbers) {
            if (!number.isEmpty()) {
                int value = Integer.parseInt(number);
                if (value < 0) {
                    throw new IllegalArgumentException("음수는 허용되지 않습니다: " + value);
                }
                sum += value;
            }
        }
        return sum;
    }
}
