package calculator.Service;

import calculator.Domain.UserInput;

public class InputValidation {
    private final UserInput userInput;

    public InputValidation(UserInput userInput) {
        this.userInput = userInput;
    }

    public void validateInput() throws IllegalArgumentException{
        String input = userInput.getUserInput();

        if(input.startsWith("//")){
            if(input.indexOf("\n") == 3)   throw new IllegalArgumentException("올바르지 않은 입력입니다.");
            char delimiter = input.charAt(2);
            if('0' <=delimiter && delimiter <= '9') throw new IllegalArgumentException("숫자는 구분자로 사용할 수 없습니다.");
            if(delimiter == '.')    throw new IllegalArgumentException(". 은 구분자로 사용할 수 없습니다.");
        }
        else{
            if(input.indexOf(0) < '0'|| '9' < input.indexOf(0)){
                throw new IllegalArgumentException("커스텀 구분자를 사용하지 않을 경우 숫자로 시작하여야 합니다.");
            }
        }
    }
}
