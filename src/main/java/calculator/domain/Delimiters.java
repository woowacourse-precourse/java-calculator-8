package calculator.domain;

import java.util.*;

public class Delimiters {

    private final Set<Character> delimiters;

    private static final Set<Character> DEFAULT_DELIMITERS = Set.of(',', ':');

    private static final String CUSTOM_DELIMITER_PATTERN_PREFIX = "//";
    private static final String CUSTOM_DELIMITER_PATTERN_SUFFIX = "\\n";

    private Delimiters(Set<Character> delimiters) {
        this.delimiters = Set.copyOf(delimiters);
    }

    public static Delimiters createFrom(String userInput) {
        Set<Character> fullDelimiters = new HashSet<>(DEFAULT_DELIMITERS);

        fullDelimiters.addAll(findCustomDelimiters(userInput));

        return new Delimiters(fullDelimiters);
    }

    private static Set<Character> findCustomDelimiters(String userInput) {
        Set<Character> customDelimiters = new HashSet<>();
        int currentIndex = 0;

        while (userInput.length() > currentIndex) {
            int startIndex = userInput.indexOf(CUSTOM_DELIMITER_PATTERN_PREFIX, currentIndex);
            if (startIndex == -1) break;

            int endIndex = userInput.indexOf(CUSTOM_DELIMITER_PATTERN_SUFFIX, startIndex + CUSTOM_DELIMITER_PATTERN_SUFFIX.length());
            if (endIndex == -1) {
                currentIndex = startIndex + 1;
                continue;
            }

            if (endIndex - startIndex != 3) {
                currentIndex = endIndex + 1;
                continue;
            }

            char customDelimiter = userInput.charAt(startIndex + 2);

            if (Character.isWhitespace(customDelimiter) || Character.isDigit(customDelimiter)) {
                currentIndex = endIndex + 1;
                continue;
            }

            customDelimiters.add(customDelimiter);
            currentIndex = startIndex + 1;
        }

        return customDelimiters;
    }

    public String getNumberPart(String userInput) {
        String regex = "//.*?\\\\n";

        String result = userInput.replaceAll(regex, "");

        return result;
    }

    public List<String> extractNumberString(String numberPart) {
        List<String> result = new ArrayList<>();

        StringBuilder regexBuilder = new StringBuilder("[");
        for (Character delimiter : delimiters) {
            regexBuilder.append(delimiter);
        }
        regexBuilder.append("]");
        String[] split = numberPart.split(regexBuilder.toString());

        return Arrays.asList(split);
    }
}
