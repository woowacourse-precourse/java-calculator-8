package calculator;

public class Application {
    public static void main(String[] args) {
        // 계산기 객체 생성
        StringCalculator calculator = new StringCalculator();

        // 일단 테스트
        String input = "5";
        int result = calculator.add(input);

        System.out.println("결과: " + result);
    }
}
