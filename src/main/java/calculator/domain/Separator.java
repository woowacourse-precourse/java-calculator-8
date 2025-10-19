package calculator.domain;

import java.util.ArrayList;
import java.util.HashSet;

public class Separator {
    private final HashSet<Character> delimiters = new HashSet<>();
    private String string;

    public Separator(String string) {
        delimiters.add(',');
        delimiters.add(':');
        this.string = string;
    }

    public void findCustomDelimiter() {
        if (string.startsWith("//")) {
            if (string.startsWith("\\n", 3)) {
                delimiters.add(string.charAt(2));
                this.string = string.substring(5);
            } else {
                throw new IllegalArgumentException("커스텀 구분자가 잘못되었음");
            }
        }
    }

    public ArrayList<String> getOperands() {
        ArrayList<String> operands = new ArrayList<>();
        int beginIdx = 0;

        for (int i = 0; i < string.length(); i++) {
            if (delimiters.contains(string.charAt(i))) {
                String operand = string.substring(beginIdx, i);
                operands.add(operand);
                beginIdx = i + 1;
            }
        }
        if (beginIdx < string.length()) {
            String operand = string.substring(beginIdx);
            operands.add(operand);
        }

        return operands;
    }
}
