package calculator;

import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.IntStream;

public class StringCalculator {

    private static final Pattern CUSTOM_DELIMITER_PATTERN = Pattern.compile("//(.)\n(.*)");
    private static final String DEFAULT_DELIMITERS = "[,:]";

    public int add(String text) {
        if (text == null || text.isBlank()) {
            return 0;
        }

        String[] numbers = split(text);
        IntStream stream = toIntStream(numbers);

        return sum(stream);
    }

    private String[] split(String text) {
        Matcher matcher = CUSTOM_DELIMITER_PATTERN.matcher(text);
        if (matcher.find()) {
            String customDelimiter = matcher.group(1);
            String numbersText = matcher.group(2);
            return numbersText.split(Pattern.quote(customDelimiter));
        }
        return text.split(DEFAULT_DELIMITERS);
    }

    private IntStream toIntStream(String[] numbers) {
        try {
            return Arrays.stream(numbers)
                    .mapToInt(Integer::parseInt);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다.");
        }
    }
    
    private int sum(IntStream stream) {
        int[] numbers = stream.toArray();
        
        long negativeCount = Arrays.stream(numbers).filter(n -> n < 0).count();
        if (negativeCount > 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
        
        return Arrays.stream(numbers).sum();
    }
}
