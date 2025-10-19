package calculator;

public class Application {

    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        final String input = camp.nextstep.edu.missionutils.Console.readLine();
        final int result = new StringCalculator().add(input);
        System.out.println("결과 : " + result);
    }
}
