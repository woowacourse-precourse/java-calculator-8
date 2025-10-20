package calculator.Service;

import calculator.Domain.UserInput;

public class UserInputService {
    public boolean containsCustomDelimiter(String input){   //커스텀 구분자가 입력에 존재하는지 확인하는 메소드
        if(input.indexOf("//") == 0) {
            if (input.indexOf("//") + 3 == input.indexOf("\\n")) return true;
        }
        return false;   //가독성이 떨어질까 우려됨
    }

    public void parseCustomDelimiter(String input, UserInput userInput) {
        if (containsCustomDelimiter(input)) {
            String customDelimiter = input.substring(input.indexOf("//" + 2), input.indexOf("\\n"));
            userInput.addDelimiter(customDelimiter);
        }
    }
}
