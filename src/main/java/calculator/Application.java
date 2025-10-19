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

        String[] numbers = new String[0];   // 구분자를 통해 나눠진 숫자 저장할 배열

        // 문자열이 ""일 경우 sum = 0
        if (input.isEmpty()){
            System.out.print(0);
            return;
        }

        // 기본 구분자인지 확인 (문자열 앞부분이 //로 시작하지 않는다면 기본 구분자)
        if (!input.startsWith("//")) {
            // 문자열을 콤마 또는 콜론으로 구분하기 위해 split() 메서드 안에 정규 표현식 넣기
            numbers = input.split(basicDelimiterRegex);
        } else {    // 커스텀 구분자
            if (matcher.find()) {
                String customDelimiter = matcher.group(1); // 커스텀 구분자 추출
                input = input.substring(matcher.end()); // 커스텀 구분자 추출 부분 제외한 문자열
                numbers = input.split(Pattern.quote(customDelimiter));  // 특수문자도 안전하게 처리
            } else{
                throw new IllegalArgumentException("잘못된 형식입니다. //와 '\n 사이에 알맞은 커스텀 구분자를"
                    + "입력하세요");
            }
        }
        int result = 0;
        // 결과 확인용
        for (String num : numbers) {
            try {
                int number = Integer.parseInt(num); // 문자열을 숫자로 변환

                // 음수 있으면 예외 처리
                if(number < 0) {
                    throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
                }

                result += number;
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("구분자로 나눈 문자열 안에 숫자가 아닌 값이 포함되어 있습니다.");
            }
        }
        System.out.println("결과 : " + result);
    }
}
