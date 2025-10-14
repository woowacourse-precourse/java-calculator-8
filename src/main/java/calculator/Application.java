package calculator;
import camp.nextstep.edu.missionutils.Console;

public class Application {

    //입력받는 함수
    public static void inputText(){
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        if(input.isEmpty()){
            System.out.println(0);
        }
        System.out.println(input);
    }

    public static void main(String[] args) {

        //입력함수 호출
        inputText();
    }
}
