package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();


        String delimiter = ",|:";


        // split & sum
        String[] parts = input.split(delimiter);
        float sum = 0;
        for (String part : parts) {
            if (part.isEmpty()) continue;

            sum += Float.parseFloat(part);
        }

        // 결과 출력
        if (sum == (int) sum)
            System.out.println("결과 : " + (int) sum);
        else
            System.out.println("결과 : " + sum);
    }
}