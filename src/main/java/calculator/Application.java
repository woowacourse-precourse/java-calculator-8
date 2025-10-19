package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        String input;

        // read input
        try {
            System.out.print("Input values to Calculator :");
            input = Console.readLine();
            System.out.println("result : "+input);
        }
        catch (Exception e) {
            System.out.println("Error: " + e);
        }
    }
}
