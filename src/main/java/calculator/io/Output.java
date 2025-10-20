package calculator.io;

public class Output {

    public static void printOnboardingMessage() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
    }

    public static void printResult(int result) {
        System.out.printf("결과 : %d", result);
    }

}
