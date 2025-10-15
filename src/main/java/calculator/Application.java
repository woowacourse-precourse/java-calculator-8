package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) throws IllegalArgumentException {
        // 덧셈할 문자열 입력
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        int sum = 0;

        // 문자열 입력을 하지 않았을 경우
        if(input.isEmpty()) sum = 0;
        else{
            // 기본 구분자(쉼표, 콜론)로 문자열 분리
            String[] stringNumbers = input.split("[,:]");
            int[] numbers = new int[stringNumbers.length];

            for(int i = 0; i < stringNumbers.length; i++){
                numbers[i] = Integer.parseInt(stringNumbers[i]);
            }

            for(int number : numbers){
                sum += number;
            }

        }

        System.out.println("결과 : " + sum);

    }
}
