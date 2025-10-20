package calculator.Service;

import calculator.Domain.UserInput;

public class UserInputService {
    private final UserInput userInput;

    public UserInputService(UserInput userInput) {
        this.userInput = userInput;
    }

    public boolean containsCustomDelimiter(UserInput userInput){   //커스텀 구분자가 입력에 존재하는지 확인하는 메소드
        if(userInput.getUserInput().indexOf("//") == 0) {
            if (userInput.getUserInput().indexOf("//") + 3 == userInput.getUserInput().indexOf("\\n")) return true;
        }
        return false;
    }

    public void parseCustomDelimiter(UserInput userInput) {
        if (containsCustomDelimiter(userInput)) {
            String input = userInput.getUserInput();
            String customDelimiter = input.substring(input.indexOf("//" + 2), input.indexOf("\\n"));
            userInput.addDelimiter(customDelimiter);
        }
    }
}
