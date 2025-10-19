package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        try{
            System.out.println("덧셈 문자열 입력");
            String input = Console.readLine();

            int result = Calculator.run(input);
            System.out.println(result);
        } catch (Exception e){
            System.out.println(e.getMessage());
        }
    }
}
