package calculator;

import camp.nextstep.edu.missionutils.Console;


public class Application {
    public static void main(String[] args) {

        // TODO: 프로그램 구현
        System.out.println("덧셈할 문자열을 입력해 주세요.");

        String input = Console.readLine();
        System.out.println("결과 : " + Cal(input));

        //인풋을 통해 문자열들을 가져와서 하나하나씩 검사해봐 반복문으로 그다음 숫자인것만 뽑아내

    }

    public static int Cal(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("입력이 비어있습니다.");

        }

        int result = 0;
        input = input.replace("\\n", "\n");

        if (input.contains(",") || input.contains(":")) {
            String[] numbers = input.split(",|:");
            for (String numStr : numbers) {
                int num = Integer.parseInt(numStr.trim());
                if (num < 0) {
                    throw new IllegalArgumentException("음수안대");
                }
                result += Integer.parseInt(numStr);

            }

        } else if (input.contains("//") && input.contains("\n")) {
            int start = input.indexOf("//") + 2;
            int end = input.indexOf("\n");
            String delimiter = input.substring(start, end);
            String numbers = input.substring(end + 1);

            String[] customs = numbers.split(delimiter);
            for (String cus : customs) {
                int num = Integer.parseInt(cus.trim());
                if (num < 0) {
                    throw new IllegalArgumentException("음수안대");
                }
                result += Integer.parseInt(cus);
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
