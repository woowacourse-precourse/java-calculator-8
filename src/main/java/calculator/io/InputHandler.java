package calculator.io;

import calculator.exception.ErrorCode;
import calculator.exception.InvalidNumberException;
import calculator.service.CalculatorService;
import java.util.List;

public class InputHandler {
    private final CalculatorService calculatorService;
    private InputHandler inputHandler;
    private final InputReader inputReader;

    public InputHandler(CalculatorService calculatorService) {
        this.calculatorService = calculatorService;
        this.inputReader = new ConsoleInputReader();
    }

    //테스트용
    public InputHandler(CalculatorService calculatorService, InputReader inputReader) {
        this.calculatorService = calculatorService;
        this.inputReader = inputReader;
    }

    public String takeCalculatorFromUser() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        return inputReader.readLine();
    }

    public void selectionCalculatorBetweenTwoTypes() throws InvalidNumberException {
        System.out.println("계산 종류를 선택해 주세요: 1. 간단계산 2. 복잡계산");

        String choice = inputReader.readLine();
        String input = takeCalculatorFromUser();

        OutputHandler outputHandler = new OutputHandler(this, calculatorService);

        if ("1".equals(choice)) {
            outputHandler.displayResultOfSimpleCalculate(input);

        } else if ("2".equals(choice)) {
            List<Integer> result = outputHandler.displayResultOfMultipleCalculate(input);
            int total = result.stream().mapToInt(Integer::intValue).sum();
            System.out.println("복잡한 계산 결과 : " + total);
        } else if(!input.equals("1") && !input.equals("2")) {
            throw new InvalidNumberException(ErrorCode.INVALID_NUMBER);
        }
    }
}



