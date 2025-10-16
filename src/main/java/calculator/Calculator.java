package calculator;

import calculator.view.InputView;
import calculator.view.OutputView;

public class Calculator {
    private final InputView inputView;
    private final OutputView outputView;
    private  final NumberParser numberParser;

    public Calculator(InputView inputView, OutputView outputView, NumberParser numberParser) {
        this.inputView = inputView;
        this.outputView = outputView;
        this.numberParser = numberParser;
    }

    public void run() {
        outputView.printRequestMessage();
        String input = inputView.readInput();

        String[] numbers = numberParser.parseNumbers(input);
        long result = sum(numbers);
        outputView.printResult(result);
    }
    private long sum(String[] numbers) {
        long sum = 0;

        if (numbers.length == 1 && numbers[0].isEmpty()) {
            return sum;
        }

        for (String number : numbers) {
            sum += validateAndParseNumber(number);
        }
        return sum;
    }

    /*
        * 문자열 숫자를 검증하고 파싱합니다.
        * @param textNumber 검증할 문자열 숫자
        * @return 파싱된 정수
        * @throws IllegalArgumentException 잘못된 입력인 경우 예외를 발생시킵니다.
     */
    private int validateAndParseNumber(String textNumber) {
        int number;

        try {
            number = Integer.parseInt(textNumber);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("잘못된 입력입니다.");
        }

        if (number < 0) {
            throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
        }
        return number;
    }
}
