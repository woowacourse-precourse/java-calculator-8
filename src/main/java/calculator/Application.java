package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        // 문자열 입력
        String st = Input.read();

        // 계산
        int result = Calculator.add(st);

        // 문자열 출력
        Output.print(result);
    }
}
