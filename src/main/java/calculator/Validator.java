package calculator;

public class Validator {
    public int validateAndReturnNumber(String s) {
        try {
            return validateNumber(s);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException();
        }
    }

    private int validateNumber(String s) {
        int pureNumber = Integer.parseInt(s);
        if (pureNumber < 0) {
            throw new IllegalArgumentException();
        }
        return pureNumber;
    }
}
