package calculator.Controller;

import calculator.DTO.UserInputDTO;
import calculator.Domain.UserInput;
import calculator.Service.InputValidation;
import calculator.Service.UserInputService;
import calculator.View.InputView;
import calculator.View.OutputView;
import camp.nextstep.edu.missionutils.Console;

public class UserInputController {
    private final UserInputService userInputService;
    private final InputValidation inputValidation;

    public UserInputController(UserInputService userInputService, InputValidation inputValidation) {
        this.userInputService = userInputService;
        this.inputValidation = inputValidation;
    }

    public UserInputDTO getUserInput() throws IllegalArgumentException{
        InputView.printInputMessage();  //안내문 출력
        String userInput = Console.readLine();
        if(userInput.length() == 0) throw new IllegalStateException("아무것도 입력되지 않았습니다.");
        inputValidation.validateInput(userInput);
        UserInputDTO userInputDTO = new UserInputDTO(userInput);

        return userInputDTO;
    }

    public Double calculateResult(UserInputDTO userInputDTO){
        UserInput userInput = new UserInput();
        userInputService.parseCustomDelimiter(userInput);
        String regex = userInputService.makeRegex(userInput);
        String[] splitNum = userInputService.parseNumbers(userInput, regex);
        Double result = userInputService.addNumbers(splitNum);
        return result;
    }

    public void printResult(Double result){
        if(result % 1 == 0){
            OutputView.printOutputMessage(result.longValue());
        }
        else OutputView.printOutputMessage(result);
    }
}
