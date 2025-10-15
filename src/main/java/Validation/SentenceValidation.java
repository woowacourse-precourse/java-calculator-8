package Validation;

import constant.MessageConstant;
import java.util.List;

public class SentenceValidation {
    public void isAllValidSeparator(String string, List<Character> separators) {
        for (char c : string.toCharArray()) {
            if (Character.isDigit(c) || c == '-') {
                continue;
            }
            if (separators.contains(c)) {
                continue;
            }
            throw new IllegalArgumentException(MessageConstant.INVALID_SEPARATOR);
        }
    }
}
