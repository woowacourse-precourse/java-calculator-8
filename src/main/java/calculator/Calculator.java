package calculator;

import java.util.ArrayDeque;
import java.util.Deque;

import camp.nextstep.edu.missionutils.Console;

public class Calculator {
    private static final int DELIMITER_MARKER = -1;
    private final Deque<Integer> numStack;
    private int sum;

    private Calculator(Deque<Integer> numStack) {
        this.numStack = numStack;
        this.sum = 0;
    }

    public static Calculator createCalculator(Deque<Integer> numStack) {
        return new Calculator(numStack);
    }

    public static Calculator createCalculatorFromInput() {
        String input = readInput();
        return createCalculator(parseAndValidateInput(input));
    }

    public static String readInput() {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        return Console.readLine();
    }

    private static Deque<Integer> parseAndValidateInput(String string) {
        Deque<Integer> numStack = new ArrayDeque<>();
        char[] chars = string.toCharArray();
        char customDelimiter = ' ';
        boolean isCustom = false;

        for(int i = 0; i < chars.length; i++){
            // 사용자 지정 구분자 사용 여부 판별
            if(i == 0 && chars[0] == '/' && chars[1] == '/' && chars[3] == '\\' && chars[4] == 'n'){
                isCustom = true;
                customDelimiter = chars[i + 2];
                i += 4; // 커스텀 구분자 선언 부분 건너뛰기
                numStack.push(DELIMITER_MARKER); // 구분자 표시용 마커 삽입
            } else if(chars[i] == ',' || chars[i] == ':' || (chars[i] == customDelimiter && isCustom)){
                numStack.push(DELIMITER_MARKER); // 기본 및 커스텀 구분자 처리
            } else if(chars[i] >= '0' && chars[i] <= '9') {
                int num = chars[i] - '0';
                if(!numStack.isEmpty() && numStack.peek() != DELIMITER_MARKER){
                    numStack.push(numStack.pop() * 10 + num); // 앞 숫자와 합쳐서 스택 업데이트
                }
                else numStack.push(num);
            } else throw new IllegalArgumentException();
        }
        return numStack;
    }

    public int calculate(){
        while(!numStack.isEmpty()){
            int num = numStack.pop();
            if(num != DELIMITER_MARKER){
                sum += num;
            }
        }
        return sum;
    }

}
