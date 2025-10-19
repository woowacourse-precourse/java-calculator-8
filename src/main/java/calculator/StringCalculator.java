package calculator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    public int add(String text) {
        if (text == null || text.isEmpty()) {
            return 0;
        }
        Matcher matcher = Pattern.compile("//(.)\n(.*)").matcher(text);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            String numbers = matcher.group(2);
            return sum(split(numbers, customDelimiter));
        }
        return sum(split(text, ",|:"));
    }
    private String[] split(String text, String delimiter) {
        return text.split(delimiter);
    }
    private int sum(String[] numbers) {
        int total = 0;
        for (String numberStr : numbers) {
            try {
                int number = Integer.parseInt(numberStr);

                if (number < 0) {
                    throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
                }
                total += number;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자 이외의 값은 입력할 수 없습니다.");
            }
        }
        return total;
    }

}
