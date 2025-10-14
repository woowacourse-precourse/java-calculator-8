package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String separator = ",:";

        String input = Console.readLine();
        if (input.startsWith("//")) {
            separator += input.substring(2); // 커스텀 구분자는 [2]부터 '\n'까지 이므로 substring 사용
            input = Console.readLine(); // 첫 줄에서 커스텀 구분자를 받았다면 두번째 입력으로 더할 문자열 받기
        }
    }
}
