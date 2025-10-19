package calculator;


public class Application {
    public static void main(String[] args) {
        StringCalculator calculator = new StringCalculator();

        try {
            calculator.run();
        } catch (Exception e) {
            System.out.println("잘못된 값을 입력했습니다");
        }
    }

}
