package calculator.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Seperator {
    private static final int CUSTOM_SEPARATOR_START_INDEX = 2;

    private String userInput;
    private String delimiters = ",|:";
    private ArrayList<Integer> operands = new ArrayList<>();
    private boolean isCustomSeparatorContained = false;
    private int lastIndex = 0;

    public Seperator(String input) {setInputString(input);}

    private void setInputString(String input) {
        userInput = input;
        validateInputString();
        setInputString();
      
        if (isCustomSeparatorContained) {
            setCustomSeparator();
            extractWithoutCustomDelimiters();
        }

        separateUserInput();
    }

    private void validateInputString() {
    boolean isFirstCustomSeparator = userInput.contains("//");
    boolean isLastCustomSeparator = userInput.contains("\\n");

    if (!isFirstCustomSeparator && !isLastCustomSeparator) {
        return;
    }

    if (isFirstCustomSeparator != isLastCustomSeparator) {
        throw new IllegalArgumentException("형식을 지켜 커스텀 구분자를 지정해야 합니다.");
    }

    if (isFirstCustomSeparator && userInput.indexOf("//") != 0) {
        throw new IllegalArgumentException("커스텀 구분자를 먼저 지정한 후 숫자를 입력하세요.");
    }

    isCustomSeparatorContained = true;
    }

    private void setInputString() {
    userInput = userInput.replace("\n", "\\n");
    }

    private void setCustomSeparator() {
        int startIndex = 0;

        startIndex = userInput.indexOf("//") + CUSTOM_SEPARATOR_START_INDEX;
        lastIndex = userInput.indexOf("\\n");

        String customDelimiter = userInput.substring(startIndex, lastIndex);
        delimiters += escapeSpecialChars(customDelimiter);
    }

    private String escapeSpecialChars(String separator) {
    return separator.replace("\\", "\\\\")
            .replace(".", "\\.")
            .replace("(", "\\(")
            .replace(")", "\\)")
            .replace("[", "\\[")
            .replace("]", "\\]")
            .replace("{", "\\{")
            .replace("}", "\\}")
            .replace("?", "\\?")
            .replace("+", "\\+")
            .replace("*", "\\*")
            .replace("|", "\\|")
            .replace("^", "\\^")
            .replace("$", "\\$");
    }

    private void extractWithoutCustomDelimiters() {
        this.userInput = userInput.substring(lastIndex + 2);
    }

    private void separateUserInput() {
        if (userInput == null || userInput.isEmpty()) {
            return;
        }
        String[] tokens = userInput.split(delimiters);

        Arrays.stream(tokens)
              .map(String::trim)
              .filter(token -> !token.isEmpty())
              .map(token -> {
                  try {
                      return Integer.parseInt(token);
                  } catch (NumberFormatException e) {
                      throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다(커스텀 구분자를 올바르게 입력하세요): \"" + token + "\"");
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
