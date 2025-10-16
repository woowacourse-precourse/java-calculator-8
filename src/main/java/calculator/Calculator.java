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
        // 빈 배열 반환 시 0 반환
        if (numbers.length == 0) {
            return 0;
        }

        long sum = 0;
        for (String number : numbers) {
            validateNotEmpty(number);
            sum += validateAndParseNumber(number);
        }
        return sum;
    }

    /**
        * 문자열 숫자를 검증하고 파싱합니다.(음수 및 숫자가 아닌 경우 예외 발생)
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

    /**
     * 중간에 빈 문자열 입력 시 예외를 발생시킵니다.("1,,2"와 같은 입력 방지)
     * @param textNumber 검증할 문자열 숫자
     * @throws IllegalArgumentException 빈 문자열인 경우 예외를 발생시킵니다.
     */
    private void validateNotEmpty(String textNumber) {
        if (textNumber.isEmpty()) {
            throw new IllegalArgumentException("연속된 구분자 또는 잘못된 형식의 입력입니다.");
        }
    }

}
