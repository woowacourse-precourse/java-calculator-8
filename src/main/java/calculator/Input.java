package calculator;
import camp.nextstep.edu.missionutils.*;
public class Input {
    private String str;

    public void readLine() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        this.str = Console.readLine();
    }

    public String getStr(){
        return this.str;
    }
}
