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
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String first = Console.readLine();

        if (first == null) {
            return "";
        }
        if (first.startsWith("//") && !first.contains("\\n") && first.indexOf('\n') == -1) {
            // 선언 줄만 들어온 경우: 본문 줄을 한 번 더 읽어 합친다.
            String second = Console.readLine();
            if (second == null) {
                second = "";
            }
            return first + "\n" + second;
        }
        return first;
    }

}
