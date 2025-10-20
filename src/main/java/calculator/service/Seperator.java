package calculator.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Seperator {
    private String userInput;
    private String delimiters = ",|:";
    private ArrayList<Integer> operands = new ArrayList<>();
    private boolean isCustomSeparatorContained = false;

    public Seperator(String inputString) {setInputString(inputString);}

    private void setInputString(String input) {
        userInput = input;
        validateInputString();
        separateUserInput();
        if (isCustomSeparatorContained) {
          
        }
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
                      throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: \"" + token + "\"");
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
