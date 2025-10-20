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

    public static List<BigInteger> converToIntegerList(String userInput){
        userInput = trimUserInput(userInput);

        var customSeparator = customSeparatorParser(userInput);
        var extractNumber = customSeparator.isEmpty() ? userInput:extractNumber(userInput);

        List<String> separators = new ArrayList<>(SEPARATORS);

        if(!customSeparator.isEmpty()){
            separators.add(customSeparator);
        }

        String regex = getRegex(separators);

        return Arrays.stream(extractNumber.split(regex))
                .filter(s -> !s.isEmpty())
                .map(BigInteger::new)
                .toList();
    }

    // todo: 커스텀 구분자는 반드시 문자열 맨 처음에 위치해야하는가?
    // todo: 커스텀 구분자는 ex.$$같이 연속 2개가 가능한가?
    // todo: 커스텀 구분자는 특수문자만 가능하다.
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
}
