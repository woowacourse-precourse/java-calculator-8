package calculator;


public class StringValidator {


    public int validateAndParseInt(String numberString) {
        try {
            int number = Integer.parseInt(numberString.trim());

            return number;

        } catch (NumberFormatException e) {

            throw new IllegalArgumentException("유효하지 않은 숫자입니다: " + numberString, e);
        }
    }
}