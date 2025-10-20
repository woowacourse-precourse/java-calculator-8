package calculator;

import calculator.Controller.UserInputController;
import calculator.DTO.UserInputDTO;
import calculator.Domain.UserInput;
import calculator.Service.InputValidation;
import calculator.Service.UserInputService;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        UserInputService userInputService = new UserInputService(new UserInput());
        InputValidation inputValidation = new InputValidation();
        UserInputController userInputController = new UserInputController(userInputService, inputValidation);

        try{
            UserInputDTO userInputDTO = userInputController.getUserInput();

            UserInput userInput = new UserInput();
            userInput.setUserInput(userInputDTO.getUserInput());

            Double result = userInputController.calculateResult(userInputDTO);
            userInputController.printResult(result);
        }catch (IllegalArgumentException e){
            System.out.println(e.getMessage());
        }
    }
}
