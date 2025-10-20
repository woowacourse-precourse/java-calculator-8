package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.Scanner;

public class Application {

    public static int stringAdd(String input) {
        // 1. 입력 오류 체크
        if(input == null || input.isEmpty()) {
            return 0;
        }

        //예외처리
        if (input.startsWith("//") && input.contains("\\n")) {
            input = input.replace("\\n", "\n");
        }

        // 2. 구분자 확인 및 처리
        String delimiter = ",|:";
        String numbers = input;

        if(input.startsWith("//")) {
            Matcher m = Pattern.compile("//(.)\n(.*)").matcher(input);
            if(!m.matches()) {
                throw new IllegalArgumentException();
            }

            delimiter = Pattern.quote(m.group(1));
            numbers = m.group(2);
        }

        // 3. 분리 및 합산
        String[] tokens = numbers.split(delimiter);
        int sum = 0;

        for(String t : tokens) {
            String token = t.trim();
            if(token.isEmpty()) continue;

            if(!token.matches("-?\\d+")) {
                throw new IllegalArgumentException();
            }

            int val = Integer.parseInt(token);

            if (val < 0) {
                throw new IllegalArgumentException();
            }

            sum += val;
        }
        return sum;
    }

    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Scanner sc = new Scanner(System.in);

        System.out.println("덧셈할 문자열을 입력해주세요.");
        String input = sc.hasNextLine() ? sc.nextLine() : "";
        String checkInput = input;

        if (input.startsWith("//") && !input.contains("\\n") && sc.hasNextLine()) {
            input = input + "\n" + sc.nextLine();
        }

        int result = stringAdd(checkInput);
        System.out.println("결과 : " + result);
    }
}
