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
            total += Integer.parseInt(numberStr);
        }
        return total;
    }

}
