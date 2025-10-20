package calculator.parser;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class InputParser {

    public static final Pattern CUSTOM_SEPARATOR_PATTERN = Pattern.compile("//(.)[\\n](.*)", Pattern.DOTALL);
    public static final List<String> SEPARATORS = Arrays.asList(",", ":");
    private static final Pattern SEPARATOR_POSSIBLE = Pattern.compile("[^a-zA-Z0-9]");


    public static List<BigInteger> converToIntegerList(String userInput){
        userInput = trimUserInput(userInput);

        var customSeparator = customSeparatorParser(userInput);
        var extractNumber = customSeparator.isEmpty() ? userInput:extractNumber(userInput);

        validateCustomSeparator(customSeparator);
        List<String> separators = new ArrayList<>(SEPARATORS);

        if(!customSeparator.isEmpty()){
            separators.add(customSeparator);
        }

        String regex = getRegex(separators);

        return Arrays.stream(extractNumber.split(regex))
                .filter(s -> !s.isEmpty())
                .map(s -> {
                    try {
                        BigInteger num = new BigInteger(s);
                        if (num.compareTo(BigInteger.ZERO) < 0) {
                            throw new IllegalArgumentException("음수는 입력할 수 없습니다");
                        }
                        return num;
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException("문자는 입력 불가능합니다");
                    }
                })
                .toList();
    }

    private static String customSeparatorParser(String userInput){
        var customSeparator = "";
        
        Matcher matcher = CUSTOM_SEPARATOR_PATTERN.matcher(userInput);

        if(matcher.matches()){
            customSeparator = matcher.group(1);
        }
        return customSeparator;
    }

    private static String extractNumber(String userInput){
        var extractedNumber = "";

        Matcher matcher = CUSTOM_SEPARATOR_PATTERN.matcher(userInput);

        if(matcher.matches()){
            extractedNumber = matcher.group(2);
        }
        return extractedNumber;
    }

    private static String trimUserInput(String userInput){
        return userInput.trim().replace("\\n", "\n");
    }

    private static String getRegex(List<String> separator){
        return separator.stream()
                .map(Pattern::quote)
                .reduce((a, b) -> a + "|" + b)
                .orElse(",");
    }

    private static void validateCustomSeparator(String separator) {
        if (separator.length() != 1) {
            throw new IllegalArgumentException("커스텀 구분자는 한 글자만 가능합니다.");
        }

        if (!SEPARATOR_POSSIBLE.matcher(separator).matches()) {
            throw new IllegalArgumentException("커스텀 구분자는 특수문자만 가능합니다.");
        }
    }
}
