package calculator;

import java.util.Scanner;
import java.util.regex.Pattern;
import java.util.Arrays;
import java.util.List;
import java.util.ArrayList;

public class Application {
    public static void main(String[] args) {
        // TODO: 프로그램 구현
        Scanner scanner = new Scanner(System.in);
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = scanner.nextLine();
        if (input == null || input.isEmpty()) {
            System.out.println("결과 : 0");
            return;
        }
        String num[];
        if (input.contains("//")){
            int index = input.indexOf("\\n");
            String custom = input.substring(2, index);
            String numbers = input.substring(index + 2);
            String temp[] = numbers.split(Pattern.quote(custom));

            List<String> list = new ArrayList<>();
            for (String s : temp){
                String[] splitNormal = s.split(",|;");
                list.addAll(Arrays.asList(splitNormal));
            }

            num = list.toArray(new String[0]);
        }
        else {
            num = input.split(",|;");
        }
        int sum = 0;
        for (String s : num){
            try{
                int a = Integer.parseInt(s);
                if (a < 0)  {
                    throw new IllegalArgumentException("입력값은 양수나 구분자여야만 합니다.");
                }
                else{
                    sum += a;
                }
            }
            catch (NumberFormatException e){
                throw new IllegalArgumentException("입력값은 양수나 구분자여야만 합니다.");
            }

        }

        System.out.println("결과 : " + sum);

        return;
    }
}