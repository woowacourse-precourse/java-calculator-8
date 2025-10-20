package calculator.View;

public class OutputView {
    public static final String OUTPUT_MESSAGE = "결과 : ";

    public static void printOutputMessage(Double result){
        System.out.println(OUTPUT_MESSAGE + result);
    }

    public static void printOutputMessage(Long result){
        System.out.println(OUTPUT_MESSAGE + result);
    }
}
