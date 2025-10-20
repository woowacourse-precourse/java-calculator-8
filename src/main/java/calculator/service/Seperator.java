package calculator.service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class Seperator {
    private String userInput;
    private String delimiters = ",|:";
    private ArrayList<Integer> operands = new ArrayList<>();

    public Seperator(String inputString) {setInputString(inputString);}

    private void setInputString(String input) {
        userInput = input;
        separateUserInput();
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
