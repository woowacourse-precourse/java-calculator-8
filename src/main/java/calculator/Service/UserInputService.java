package calculator.Service;

import calculator.Domain.UserInput;

import java.util.List;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

public class UserInputService {
    private final UserInput userInput;

    public UserInputService(UserInput userInput) {
        this.userInput = userInput;
    }

    public boolean containsCustomDelimiter(UserInput userInput){   //커스텀 구분자가 입력에 존재하는지 확인하는 메소드
        if(userInput.getUserInput().indexOf("//") == 0 && userInput.getUserInput().indexOf("\\n") == 3) return true;
        return false;
    }

    public void parseCustomDelimiter(UserInput userInput) {
        if (containsCustomDelimiter(userInput)) {
            String input = userInput.getUserInput();
            String customDelimiter = input.substring(input.indexOf("//") + 2, input.indexOf("\\n"));
            userInput.addDelimiter(customDelimiter);
        }
    }

    public String makeRegex(UserInput userInput){ //구분자를 이용하여 정규식을 생성하는 메소드
        List<String> delimiters = userInput.getDelimiters();
        return delimiters.stream()
                .map(Pattern::quote)
                .collect(Collectors.joining("|"));
    }

    public String[] parseNumbers(UserInput userInput, String regex){
        String input = userInput.getUserInput();
        if(input.isEmpty()) return new String[0];
        if(input.startsWith("//")) input = input.substring(input.indexOf("\\n")+2);
        String[] splitNum = input.split(regex);

        return splitNum;
    }

    public Double addNumbers(String[] splitNum){
        double sum = 0;

        for(String nums : splitNum){
            sum += Double.parseDouble(nums);
        }
        return sum;
    }
}
