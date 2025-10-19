package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Application {

    private static int sum(String[] numbers){
        int sum = 0;
        for(String number: numbers){
            try{
                // 공백을 제거하고 정수형으로 변환.
                int num = Integer.parseInt(number.trim());

                if(num < 0){
                    throw new IllegalArgumentException("음수는 입력할 수 없습니다.");
                }

                sum += num;
            } catch(NumberFormatException e){
                // 정수형 변화에 실패시 예외 발생.
                throw new IllegalArgumentException("정수형 변환 실패");
            }
        }
        return sum;

    }

    private static int solution(String str){
        // 빈 문자열이면 0을 반환
        if(str == null || str.isEmpty()){
            return 0;
        }

        str = str.replace("\\n", "\n");

        // 커스텀 구분자가 있는지 확인, 있다면 구분자와 숫자 문자열을 분리함.
        Matcher matcher = Pattern.compile("//(.)\\n(.*)").matcher(str);
        String[] numbers;

        if(matcher.find()){
            String customDelimiter = matcher.group(1); // 커스텀 구분자 추출
            String numbersText = matcher.group(2);     // 숫자 부분 추출

            numbers = numbersText.split(Pattern.quote(customDelimiter));
        }else{
            // 커스텀 구분자가 없으면 기본 구분자 (',', ':') 사용.
            numbers = str.split("[,:]");
        }

        return sum(numbers);
    }

    public static void main(String[] args) {
        // TODO: 프로그램 구현

        System.out.println("덧셈할 문자열을 입력해 주세요.");                // 입력 양식
        String str = camp.nextstep.edu.missionutils.Console.readLine(); // 구분자와 양수로 구성된 문자열을 입력받음.

        int result = solution(str);

        System.out.print("결과 : " + result);                             // 출력 양식

    }
}
