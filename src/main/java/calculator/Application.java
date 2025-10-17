package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input=Console.readLine();
        try{
            int result=StringCalculator.calculate(input);
            System.out.println("결과 : "+result);
        }catch (IllegalArgumentException e){
            System.err.println("입력 오류"+e.getMessage());
            throw e;
        }
    }
}
