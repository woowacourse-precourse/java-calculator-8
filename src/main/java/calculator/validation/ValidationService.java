package calculator.validation;

import calculator.errorMessage.ErrorMessage;

public class ValidationService {

    public String validateInput(String input){
        if(input.isEmpty()) return "0";
        if(input.isBlank()) {
            throw new IllegalArgumentException(ErrorMessage.INPUT_IS_BLANK);
        }
        return input;
    }

    public Long validateAfterSeparating(String value) {
        Long nowValue;
        try{
            nowValue = Long.parseLong(value);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(ErrorMessage.NOT_NUMBER);
        }
        if(nowValue<0) {
            throw new IllegalArgumentException(ErrorMessage.HAS_MINUS_VALUE);
        }

        return nowValue;
    }

    public void validateCustomDelimiter(String input, int startIndex, int endIndex){

        if(endIndex==-1||startIndex>endIndex || startIndex>=input.length()) {
            throw new IllegalArgumentException(ErrorMessage.BAD_CUSTOM_DELIMITER_FORMAT);
        }

        if(endIndex-startIndex>1) {
            throw new IllegalArgumentException(ErrorMessage.CUSTOM_DELIMITER_IS_CHAR);
        }
    }

}
