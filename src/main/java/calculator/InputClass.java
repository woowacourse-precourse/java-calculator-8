package calculator;
import camp.nextstep.edu.missionutils.Console;


/**
 * 콘솔 입력 처리를 담당할 Class
 */
public final class InputClass {

    public InputClass(){}


    /**
     * 콘솔에서 수식 입력을 받아서 반환하는 메서드
     * @return 수식 문자열
     */
    public static String readExpressionInput(){

        return Console.readLine();
    }

}
