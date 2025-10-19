package calculator;
import java.util.Arrays;
import java.util.regex.Pattern;

public class Calculator {

    // 덧셈 계산
    public static int add(String input){

        // 빈 문자열이면 0 반환
        if(input == null || input.isBlank()) return 0;
        input = input.replace("\\n", "\n"); // 이스케이프 삭제
        int[] numbers = split(filterNumbers(input), separator(input));
        valid(numbers);

        return Arrays.stream(numbers).sum();
    }

    // 숫자만 걸러내기
    public static String filterNumbers(String input) {
        if(input.startsWith("//") && input.contains("\n")){
            int customEndIndex = input.indexOf("\n");
            return input.substring(customEndIndex + 1);
        }
        return input;
    }

    // 구분자 찾기
    public static String separator(String input){

        // 커스텀 문자 가능성 확인
        if(input.startsWith("//") && input.contains("\n")){

            int customEndIndex = input.indexOf("\n");
            return input.substring(2, customEndIndex);
        }

        return "[,:]";
    }

    // 문자열 자르기
    public static int[] split(String input, String separator){

        String[] stringSplit = input.split(separator);

        try{
            return Arrays.stream(stringSplit)
                    .filter(e -> !e.isBlank())
                    .mapToInt(Integer::parseInt)
                    .toArray();
        }catch(NumberFormatException e){
            // 숫자 외에 다른게 들어가 있을 시
            throw new IllegalArgumentException("숫자만 쓰세요!");
        }
    }

    // 문자열 검증
    public static void valid(int[] numbers){

        for (int number : numbers) {
            if(number < 0) throw new IllegalArgumentException("음수는 허용하지 않습니다.");
        }

        //TODO 추가 검증 로직 구현
    }
}
