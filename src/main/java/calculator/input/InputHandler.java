package calculator.input;

import calculator.config.CalculatorConfig;
import camp.nextstep.edu.missionutils.Console;

/**
 * 사용자 입력을 처리한다.
 * inputForAddition : 덧셈할 문자열을 입력 받기 위한 메소드
 */
public class InputHandler {

    /**
     * "덧셈"을 위한 문자열 입력
     */
    public String inputForAddition() {

        // "덧셈할 문자열을 입력해 주세요."를 출력한다.
        System.out.println(CalculatorConfig.ADDITION_INPUT_PROMPT);

        try {
            // 문자열을 입력 받는다.
            String input = Console.readLine();
            
            // 입력받은 문자열을 반환한다.
            return input != null ? input : "";
        } catch (Exception e) {
            // 입력 오류 시 빈 문자열을 반환한다.
            return "";
        }
    }
}

