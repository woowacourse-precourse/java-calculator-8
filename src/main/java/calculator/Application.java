package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Pattern;
import java.util.regex.Matcher;
import java.util.Arrays;


public class Application {

    public static void main(String[] args) {
        // 총합 int 변수 선언
        int sum = 0;

        // Regex로 활용할 String 선언
        String regexDefault = "^[1-9]\\d*([,:]+[1-9]\\d*)*$";
        String regexCustom = "^\\/\\/.+\\\\n[1-9]\\d*(.+[1-9]\\d*)*$";

        // 인풋 입력받기
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();

        // 유효한 입력값인지 확인
        // 첫번째 if문은 더하려는 수가 양의 정수이고 쉼표 또는 콜론을 구분자로 가지는 경우
        // 두번째 if문은 더하려는 수가 양의 정수이고 커스텀 구분자를 가지는 경우
        // 마지막 else는 잘못된 입력값이 입력된 경우
        if (Pattern.matches(regexDefault, input)) {
            String[] nums = input.split(",|:");
            
            for (String num : nums) {
                sum += Integer.parseInt(num);
            }

        } else if (Pattern.matches(regexCustom, input)) {
            String regexDelimiter = "^\\/\\/(.*?)\\\\n(.*)$";
            Pattern.matches(regexDelimiter, input);
            Pattern pattern = Pattern.compile(regexDelimiter);
            Matcher matcher = pattern.matcher(input);
        
            if (matcher.find()) {
                String customDelimiter = matcher.group(1);
                String searchText = matcher.group(2);
                String[] nums = searchText.split(customDelimiter);
            
                for (String num : nums) {
                    sum += Integer.parseInt(num);
                }
            }
        } else {
            throw new IllegalArgumentException("Invalid Input.");
        }
        
        // 결과 출력
        System.out.println("결과 : " + sum);
    }
}
