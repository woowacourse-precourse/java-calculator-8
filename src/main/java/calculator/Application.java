package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 종료
        if (input.equals("종료")) {
            System.out.println("계산기를 종료합니다.");
            return;
        }

        String delimiter = ",|:";
        String numbers="";

        // 커스텀 구분자 처리
        if (input.startsWith("//")) {
            int idx = input.indexOf("\\n"); // '\n' 문자열 기준
            String custom = input.substring(2, idx); // //와 \n 사이가 구분자
            String[] customs=custom.split(",");
            numbers = input.substring(idx + 2);// \n 이후가 숫자 부분

            for (String d: customs) {
                delimiter += "|" + java.util.regex.Pattern.quote(d);
            }
        }
        else {
            numbers = input;
        }

        // split & sum
        String[] parts = numbers.split(delimiter);
        float sum = 0;
        for (String part : parts) {
            if (part.isEmpty()) continue;
            if (!part.matches("\\d+(\\.\\d+)?")) {
                throw new IllegalArgumentException("Invalid input");
            }
            sum += Float.parseFloat(part);
        }

        // 결과 출력
        if (sum == (int) sum)
            System.out.println("결과 : " + (int) sum);
        else
            System.out.println("결과 : " + sum);
    }
}