package calculator;

import camp.nextstep.edu.missionutils.Console;

import java.util.ArrayList;
import java.util.List;


public class Application {

    private static long stringAdditionCalculator(String input) {
        if (input == null || input.isEmpty()) {
            throw new IllegalArgumentException("입력이 비어 있습니다.");
        }

        List<Character> delimiters = new ArrayList<>(); // 허용 구분자 리스트
        String numberPart;

        if (Character.isDigit(input.charAt(0))) { // 기본 구분자
            delimiters.add(',');
            delimiters.add(':');
            numberPart = input;
        } else if (input.startsWith("//")) { //커스텀 구분자
            if (input.indexOf("\\n") != 3) { // 커스텀 구분자는 문자 1개 (인덱스 2)
                throw new IllegalArgumentException("커스텀 구분자 입력 형식이 잘못되었습니다.");
            }
            delimiters.add(input.charAt(2));
            numberPart = input.substring(5);
        } else {
            throw new IllegalArgumentException("입력 형식이 잘못되었습니다.");
        }

        return calculateSum(numberPart, delimiters);
    }

    private static long calculateSum(String numberPart, List<Character> delimiters) {
        long sum = 0;
        return sum;
    }


    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.\n");
        String input = Console.readLine();
        long result = stringAdditionCalculator(input);
        System.out.println("결과 : "+result);
        Console.close();
    }
}
