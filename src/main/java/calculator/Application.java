package calculator;
import camp.nextstep.edu.missionutils.Console;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {
    public static void main(String[] args) {
        System.out.println("덧셈할 문자열을 입력해 주세요.");
        String input = Console.readLine();
        String basicDelimiterRegex = "[,:]";
        String customDelimiterRegex = "^//(.+)\\\\n";
        Pattern pattern = Pattern.compile(customDelimiterRegex);
        Matcher matcher = pattern.matcher(input);

        String[] numbers;   // 구분자를 통해 나눠진 숫자 저장할 배열

        // 문자열이 ""일 경우 sum = 0
        if (input.isEmpty()){
            System.out.print(0);
            return;
        }

        // 기본 구분자인지 확인 (문자열 앞부분이 //로 시작하지 않는다면 기본 구분자)
        if (!input.startsWith("//")) {
            // 문자열을 콤마 또는 콜론으로 구분하기 위해 split() 메서드 안에 정규 표현식 넣기
            numbers = input.split(basicDelimiterRegex);
            // 결과 확인용
            for (String num : numbers) {
                System.out.println(num);
            }
        } else {    // 커스텀 구분자
            if (matcher.find()) {
                String customDelimiter = matcher.group(1); // 커스텀 구분자 추출
                System.out.println(customDelimiter);
            }
        }
    }
}
