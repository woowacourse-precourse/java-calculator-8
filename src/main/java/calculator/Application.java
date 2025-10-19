package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import camp.nextstep.edu.missionutils.Console;

public class Application {

    private static List<String> separators = new ArrayList<>(Arrays.asList(",",":"));
    public static void main(String[] args) {

        System.out.println("덧셈할 문자열을 입력해 주세요.");
        int answer =0;
        String numbers = "";

        //1. 문자열 입력 받기
        String input = Console.readLine();

        if (input == null || input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }

        //2. 구분자
        // , 또는 :
        // 커스텀 //와 \n 사이
        numbers = addSeparator(input);

        //3. 계산
        answer = calculatorNumbers(numbers);

        System.out.println("결과 : "+answer);
    }


    private static String addSeparator(String input)
    {
        if (input.contains("//")) {
            // 문자로 들어온 \n 을 실제 줄바꿈으로 변환
            input = input.replace("\\n", "\n");

            if (input.contains("\n")) {
                String[] inputTokens = input.split("\n");

                if (inputTokens.length < 2) {
                    throw new IllegalArgumentException("커스텀 구분자 뒤에 숫자가 없습니다.");
                }

                String separator = inputTokens[0].replaceAll("//", "");
                separators.add(separator);

                return inputTokens[1];
            } else {
                throw new IllegalArgumentException("커스텀 구분자 형식이 올바르지 않습니다.");
            }
        }
        else {
            return input;
        }
    }

    private static int calculatorNumbers(String numbers)
    {
        int answer = 0;

        String regex = String.join("|", separators);
        String[] tokens = numbers.split(regex);

        for (String token : tokens) {
            if (token.isEmpty()) continue;

            try {
                int num = Integer.parseInt(token);

                if (num < 0) {
                    throw new IllegalArgumentException("음수는 허용되지 않습니다.");
                }

                answer += num;

            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("잘못된 숫자 형식입니다.");
            }
        }

        return answer;
    }
}
