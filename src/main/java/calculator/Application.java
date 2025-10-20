package calculator;

import java.util.Scanner;

public class Application {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = sc.nextLine();
        try {
            int ans = add(input);
            System.out.println("결과 : " + ans);
        } catch (IllegalArgumentException e) {
            e.printStackTrace();
        }


    }

    public static int add(String input) {
        if(input == null || input.isEmpty()) {
            return 0;
        }

        String delimeter = ",|:";

        if(input.startsWith("//")) {
            int newLineIndex = input.indexOf("\n");
            if (newLineIndex == -1) {
                throw new IllegalArgumentException("커스텀 구분자 형식이 잘못되었습니다.");
            }

            delimeter = input.substring(2, newLineIndex);
            input = input.substring(newLineIndex + 1);
        }

        String[] tokens = input.split(delimeter);
        int sum = 0;

        for(String token : tokens) {
            if (token.isEmpty()) {
                throw new IllegalArgumentException("빈 값이 포함되어 있습니다.");
            }

            int number;
            try {
                number = Integer.parseInt(token);
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("숫자가 아닌 값이 포함되어 있습니다: " + token);
            }
            if(number < 0) {
                throw new IllegalArgumentException("음수는 허용되지 않습니다: " + number);
            }
            sum += number;
        }
        return sum;
    }

}

