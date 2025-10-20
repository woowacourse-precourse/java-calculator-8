package calculator.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Seperator {
    private static final Pattern CUSTOM_SEPARATOR_PATTERN = Pattern.compile("//(.+)\\\\n(.*)");

    private String userInput;
    private String delimiters = ",|:";
    private ArrayList<Integer> operands = new ArrayList<>();

    public Seperator(String input) {
        this.userInput = input;
        handleCustomSeparator();
        separateUserInput();
    }

private void handleCustomSeparator() {
    Matcher matcher = CUSTOM_SEPARATOR_PATTERN.matcher(userInput);
    if (matcher.find()) {
        String customDelimiter = matcher.group(1);
        String targetString = matcher.group(2);

        if (customDelimiter.isEmpty()) {
            throw new IllegalArgumentException("커스텀 구분자는 최소 1글자 이상이어야 합니다.");
        }

        delimiters += "|" + Pattern.quote(customDelimiter); 
        userInput = targetString;
    }
}

    private void separateUserInput() {
        if (userInput == null || userInput.isEmpty()) return;

        String[] tokens = userInput.split(delimiters);

        System.out.println(Arrays.toString(tokens));

        Arrays.stream(tokens)
                .map(String::trim)
                .filter(token -> !token.isEmpty())
                .map(token -> {
                    try {
                        return Integer.parseInt(token);
                    } catch (NumberFormatException e) {
                        throw new IllegalArgumentException(
                                "숫자가 아닌 값이 포함되어 있습니다(커스텀 구분자를 올바르게 입력하세요): " + token
                        );
                    }
                })
                .peek(num -> {
                    if (num < 0) {
                        throw new IllegalArgumentException("숫자는 양수를 입력해야 합니다. 잘못된 숫자: " + num);
                    }
                })
                .forEach(operands::add);
    }

    public List<Integer> getInputNumber() {
        return Collections.unmodifiableList(operands);
    }
}
