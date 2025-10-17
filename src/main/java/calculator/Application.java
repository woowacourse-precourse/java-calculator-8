package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    private static final String INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요.";

    public static void main(String[] args) {

        String value = readInput();
        int sum = calculate(value);
    }

    private static String readInput(){
        System.out.println(INPUT_MESSAGE);
        return Console.readLine();
    }

    private static int calculate(String value){
        if(value.isEmpty()){
            return 0;
        }

        // 이후에 계산 로직 추가 예정 (임시 반환)
        return 1;
    }
}
