package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현

        // parameters
        String input;
        int result;

        // read input
        try {
            System.out.print("Input values to Calculator :");
            input = Console.readLine();

            // input 공백 문자 처리
            if ( !input.isEmpty() ) {
                result = 1;
            }
            else {
                result = 0;
            }

            System.out.println("result : "+result);
        }
        catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
