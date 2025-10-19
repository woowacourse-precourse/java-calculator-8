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
}
