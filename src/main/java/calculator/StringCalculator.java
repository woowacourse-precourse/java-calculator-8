package calculator;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class StringCalculator {

    public static int add(String input) {
        if (input == null || input.isBlank()) return 0;

        ParseResult pr = parse(input);

        String regex = joinAsRegex(pr.delimiters());
        String[] tokens = pr.numbers().split(regex, -1);

        int sum = 0;
        for (String token : tokens) {
            sum += Integer.parseInt(token);
        }
        return sum;
    }

    private static ParseResult parse(String input) {
        List<String> delimiters = new ArrayList<>(List.of(",", ":"));

        return new ParseResult(delimiters, input);
    }

    private static String joinAsRegex(List<String> delimiters) {
        List<String> q = new ArrayList<>(delimiters.size());
        delimiters.forEach(s -> q.add(Pattern.quote(s)));

        return String.join("|", q);
    }

    private record ParseResult(List<String> delimiters, String numbers) {}
}
