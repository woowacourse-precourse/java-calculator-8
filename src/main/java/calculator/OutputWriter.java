package calculator;

public class OutputWriter {
    public void printCalculationRequest() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
    }

    public void printCalculationResponse(int result) {
        System.out.print("결과 : ");
        System.out.println(result);
    }

    public void printMessage(String message) {
        System.out.println(message);
    }
}
