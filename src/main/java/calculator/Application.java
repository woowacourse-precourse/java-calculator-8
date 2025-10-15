package calculator;

import camp.nextstep.edu.missionutils.Console;


public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        //인풋을 통해 문자열들을 가져와서 하나하나씩 검사해봐 반복문으로 그다음 숫자인것만 뽑아내
        System.out.println("결과 : " + Cal(input));
    }

    public static int Cal(String input) {
        int result = 0;

        if (input.contains(",") || input.contains(":")) {
            String[] numbers = input.split(",|:");
            for (String numStr : numbers) {
                result += Integer.parseInt(numStr);
            }
        } else {
            for (int i = 0; i < input.length(); i++) {
                char ch = input.charAt(i);
                if (Character.isDigit(ch)) {
                    result += Character.getNumericValue(ch);
                }
            }
        }

        return result;
    }


}
