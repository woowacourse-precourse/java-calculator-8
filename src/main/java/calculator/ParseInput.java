package calculator;

import java.util.ArrayList;
import java.util.List;

public class ParseInput {

    static boolean checkCustomDelimiter(Data data) {
        if (data.input().length() < 5) {
            return false; // it doesn't custom delimiter
        }

        // have to check -> is custom?
        if (data.input().charAt(0) == '/'
                && data.input().charAt(1) == '/'
                && data.input().charAt(3) == '\\'
                && data.input().charAt(4) == 'n') {
            return true; // it has custom delimiter
        }
        return false; // it doesn't custom delimiter
    }

    static boolean checkStringsIsDigit(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }

    public static Data run(Data data) {
        // 1. check ""
        if (data.input() == null || data.input().isEmpty()) {
            throw new IllegalArgumentException("Input cannot be null or emtpy string");
        }

        // 2. set local vals for updating DTO
        String currentInput = data.input();
        String currentDelimiter = data.delimiters();
        List<String> currentOperand = new ArrayList<>();

        // 3. check custom delimiter
        if (checkCustomDelimiter(data)) {
            // it has custom delimiter
            currentDelimiter += currentInput.charAt(2);
            currentInput = currentInput.substring(5);
        }

        // 4. split by delimiters
        String[] tmp = currentInput.split("[" + currentDelimiter + "]");
        for (String s : tmp) {
            if (!s.isEmpty()) {
                currentOperand.add(s);
            }
        }

        // 4. check non-digit: operand
        for (String s : currentOperand) {
            if (!checkStringsIsDigit(s)) {
                throw new IllegalArgumentException("can only positive numbers");
            }
            if (Long.parseLong(s) > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Each operand must not exceed the int range.");
            }
        }
        return new Data(currentInput, currentDelimiter, currentOperand, data.result());
    }
}
