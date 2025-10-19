package calculator;

import java.util.List;

/**
 * List<String> for storing Operands.
 */
public record OperandList(List<String> value) {

    /**
     * Creates an InputString. It does not allow null.
     */
    public OperandList {
        if (value == null) {
            throw new IllegalArgumentException("Operand cannot be null");
        }
        checkListValidation(value);
    }

    /**
     * Checks List's validation: null, non-digit, integer overflow.
     */
    public void checkListValidation(List<String> list) {
        for (String s : list) {
            if (s == null) {
                throw new IllegalArgumentException("Operand cannot be null");
            }
            if (!checkStringsIsDigit(s)) {
                throw new IllegalArgumentException("Operand cannot be non-digit");
            }
            if (Long.parseLong(s) > Integer.MAX_VALUE) {
                throw new IllegalArgumentException("Operand cannot be greater than Integer.MAX_VALUE");
            }
        }
    }

    /**
     * Checks if that string has non-digit elements.
     */
    public boolean checkStringsIsDigit(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (!Character.isDigit(c)) {
                return false;
            }
        }
        return true;
    }
}
