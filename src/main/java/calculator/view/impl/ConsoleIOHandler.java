package calculator.view.impl;

import calculator.view.IOHandler;
import camp.nextstep.edu.missionutils.Console;

/**
 * 콘솔을 통해 입출력을 처리하는 IOHandler의 구현체.
 *
 * @author JBumLee
 * @version 1.0.0
 * @since 2025.10.15
 */
public class ConsoleIOHandler implements IOHandler {

    /**
     * {@inheritDoc}
     * <p>
     * 콘솔에 입력 안내 메시지를 출력하고, 사용자의 입력을 한 줄 읽어들인다.
     */
    @Override
    public String readInput() {
        System.out.println(INPUT_MESSAGE);
        return Console.readLine();
    }

    /**
     * {@inheritDoc}
     * <p>
     * 계산 결과를 콘솔에 "결과 : " 접두사와 함께 출력한다.
     */
    @Override
    public void printResult(int result) {
        System.out.println(RESULT_MESSAGE_PREFIX + result);
    }
}