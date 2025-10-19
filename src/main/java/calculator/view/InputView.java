package calculator.view;

import camp.nextstep.edu.missionutils.Console;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class InputView {

    private static final String REST_SEPARATOR = ",";
    private static final String COLON_SEPARATOR = ":";
    private static final String SEPARATOR_BEFORE_CUSTOM = "//";
    private static final String SEPARATOR_AFTER_CUSTOM = "\\n";
    private static final String SEPARATOR_AFTER_CUSTOM_FOR_REGEX = "\\\\n";
    private static final int BEFORE_STRING_INDEX = 0;
    private static final int AFTER_STRING_INDEX = 1;

    private static final String INPUT_INFORMATION = "덧셈할 문자열을 입력해 주세요.";
    private static final String EXCEPTION_SINGLE_CUSTOM_SEPARATOR = "커스텀 구분자를 정상적으로 인식할 수 없습니다.";
    private static final String EXCEPTION_WRONG_INPUT_MESSAGE = "잘못된 값을 입력하였습니다.";
    private static final String EXCEPTION_NOT_BLANK = "입력은 공백일 수 없습니다.";

    private InputView() {
    }

    public static InputView create() {
        return new InputView();
    }

    public String userInput() {
        String userInput = Console.readLine();
        validateInput(userInput);
        return userInput;
    }

    public void printInputInfo() {
        System.out.println(INPUT_INFORMATION);
    }

    public boolean isContainCustomSeparator(String input) {
        boolean isContainBeforeCustomSeparator = input.contains(SEPARATOR_BEFORE_CUSTOM);
        boolean isContainAfterCustomSeparator = input.contains(SEPARATOR_AFTER_CUSTOM);

        if (isContainBeforeCustomSeparator ^ isContainAfterCustomSeparator) {
            throw new IllegalArgumentException(EXCEPTION_SINGLE_CUSTOM_SEPARATOR);
        }
        return isContainBeforeCustomSeparator & isContainAfterCustomSeparator;
    }

    public String getCustomSeparator(String input) {
        return input.split(SEPARATOR_BEFORE_CUSTOM)[AFTER_STRING_INDEX].split(
                SEPARATOR_AFTER_CUSTOM_FOR_REGEX)[BEFORE_STRING_INDEX];
    }

    public String getInputStringWithoutCustomSeparator(String input) {
        return input.split(SEPARATOR_AFTER_CUSTOM_FOR_REGEX)[AFTER_STRING_INDEX];
    }

    public String getRegexString(String customSeparator) {
        String base = REST_SEPARATOR + "|" + COLON_SEPARATOR;
        if (!customSeparator.isBlank()) {
            base += "|" + customSeparator;
        }
        return base;
    }

    public List<Integer> getNumbers(String input, String regex) {
        if (input.isEmpty()) {
            return null;
        }

        try {
            return Arrays.stream(input.split(regex))
                    .map(Integer::parseInt).collect(Collectors.toList());
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(EXCEPTION_WRONG_INPUT_MESSAGE);
        }
    }

    public List<Integer> parseNumbers() {
        List<Integer> numbers;
        String customSeparator = "";
        String regex;

        String userInput = userInput();
        if (isContainCustomSeparator(userInput)) {
            customSeparator = getCustomSeparator(userInput);
            userInput = getInputStringWithoutCustomSeparator(userInput);
        }

        regex = getRegexString(customSeparator);
        numbers = getNumbers(userInput, regex);
        return numbers;
    }

    public void validateInput(String input) {
        if (!input.isEmpty() && input.isBlank()) {
            throw new IllegalArgumentException(EXCEPTION_NOT_BLANK);
        }
    }
}
