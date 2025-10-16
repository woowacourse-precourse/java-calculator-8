package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args){
        // 덧셈할 문자열 입력
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 합 기본 값
        int sum = 0;

        // 기본 구분자
        String separator = ",:";

        if(input.isEmpty()) sum = 0; // 문자열 입력을 하지 않았을 경우
        else{
            // 커스텀 구분자
            if(input.contains("//") && input.contains("\\n")){
                int start = input.indexOf("//") + 2;
                int end = input.indexOf("\\n");
                String customSeparator = input.substring(start, end);
                separator += customSeparator;
                input = input.replace("//" + customSeparator + "\\n", "");
            }
            // 기본 구분자(쉼표, 콜론)로 문자열 분리
            String[] stringNumbers = input.split("["+ separator + "]");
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
