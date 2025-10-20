package calculator.view;

public abstract class OutputView {
    public static void printResult(int answer) {
        System.out.println("결과 : " + answer);
    }

    public static void printError(Exception e) {
        System.out.println(e.getMessage());
    }
}
