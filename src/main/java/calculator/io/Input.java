package calculator.io;

import camp.nextstep.edu.missionutils.Console;

public class Input {

    public static String getInput() {
        // 입력 받기 및 앞뒤 공백 제거
        return Console.readLine().trim();
    }

}
