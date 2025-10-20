package calculator.parser;

import calculator.validate.InputValidate;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import static calculator.validate.InputValidate.validateCustomSeparator;
import static calculator.validate.InputValidate.validateCustomSeparatorIndex;

public class InputParser {

    public static final Pattern CUSTOM_SEPARATOR_PATTERN = Pattern.compile("//(.)[\\n](.*)", Pattern.DOTALL);
    public static final List<String> SEPARATORS = Arrays.asList(",", ":");


    public static List<BigInteger> converToIntegerList(String userInput){
        userInput = trimUserInput(userInput);

        validateCustomSeparatorIndex(userInput);

        var customSeparator = customSeparatorParser(userInput);
        var extractNumber = customSeparator.isEmpty() ? userInput:extractNumber(userInput);

        List<String> separators = new ArrayList<>(SEPARATORS);

        if(!customSeparator.isEmpty()){
            validateCustomSeparator(customSeparator);
            separators.add(customSeparator);
        }

        String regex = getRegex(separators);

        return Arrays.stream(extractNumber.split(regex))
                .filter(s -> !s.isEmpty())
                .map(InputValidate::validateUserInput)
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
}
