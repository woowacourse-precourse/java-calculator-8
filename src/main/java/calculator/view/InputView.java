package calculator.view;

import camp.nextstep.edu.missionutils.Console;

public class InputView {

    // todo 사용자의 입력을 받는 공간입니다.
    public static String getUserInput() {
        System.out.println("계산할 숫자를 입력해주세요!");
        return Console.readLine();
    }
}
