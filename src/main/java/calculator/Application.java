package calculator;

import calculator.calculate.CalculateService;
import calculator.input.InputService;
import calculator.input.Numbers;
import calculator.output.OutputService;

/**
 * <h2>문자열 덧셈 계산기</h2>
 * 문자열의 숫자를 추출해서 더합니다.
 *
 * @author Jaeik
 * @since 2025.10.14
 */
public class Application {

    /**
     * <h3>메인 함수</h3>
     * 문자열 덧셈 계산기를 실행합니다.
     *
     * @param args 명령줄 인자
     * @author Jaeik
     * @since 2025.10.15
     */
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        InputService inputService = new InputService();
        Numbers numbers = inputService.inputProcess();
        CalculateService calculateService = new CalculateService();
        Number number = calculateService.processCalculate(numbers);
        OutputService outputService = new OutputService();
        String result = outputService.outputProcess(number);
        System.out.println("결과 : " + result);
    }
}
