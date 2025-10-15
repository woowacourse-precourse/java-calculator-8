package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 기본 구분자인지 확인 (문자열 앞부분이 //로 시작하지 않는다면 기본 구분자)
        if (!input.startsWith("//")){
            System.out.println(input);
        }

        System.out.println(input);
    }
}
