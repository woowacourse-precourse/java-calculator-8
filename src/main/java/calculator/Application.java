package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        // 1) 한 줄만 읽는다
        String input = Console.readLine();

        // 2) 만약 문자 그대로의 "\n"이 들어왔다면 실제 개행으로 치환
        //    예: "//;\\n1;2;3"  ->  "//;\n1;2;3"
        if (input != null && input.contains("\\n")) {
            input = input.replace("\\n", "\n");
        }

        // 3) 계산 후 정확한 포맷으로 출력
        int result = StringCalculator.add(input);
        System.out.println("결과 : " + result);
    }
}
