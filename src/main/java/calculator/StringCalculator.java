package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringCalculator {
    /*
        기능 2: 기본 연산, 입력 문자열 처리 (parser, delimiter)
        - 빈 값/null: "" 또는 null -> result = 0
        - 기본 구분자: , 와 :으로 문자열 분리
     */
    public double add(String text)
    {
        // 2-1. 빈 값/null 처리
        if (text == null || text.trim().isEmpty()){
            return 0.0;
        }

        // 2-2. 기본 구분자(, :)로 분리 -> 3. delimiter 정의로 수정
        String delimiter = "[,:]";
        String numberText = text;

        // 3-1. 커스텀 구분자 확인
        Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(text);

        // 3-2. 구분자 기준 문자열 분리 -> 수정:
        String[] numbers;
        //= numberText.split(Pattern.quote(delimiter));

        // 3 수정: 커스텀 있으면 patter 없으면 사용 안 함
        if (matcher.find()){
            delimiter = matcher.group(1);
            numberText = matcher.group(2);
            numbers = numberText.split(Pattern.quote(delimiter));
        }
        else{
            // 기본 구분자의 경우
            numbers = numberText.split(delimiter);
        }


        // 2-3. 분리된 문자열(숫자) 합산 -> 3. delimiter에 따라 분기
        // -> 4. 예외 처리
        double sum = 0.0;
        for (String numStr : numbers){
            // 4-1. 빈 문자열은 건너뜀
            if (numStr.trim().isEmpty()) {
                continue;
                //sum += Double.parseDouble(numStr.trim());
            }

            // 4-2. 비어있지 않은 경우만
            try{
                double number = Double.parseDouble(numStr.trim());
                // 4-3. 음수인지 검사
                if (number<0){
                    throw  new IllegalArgumentException("음수 입력 불가");
                }
                sum += number;

            } catch (NumberFormatException e){
                // 4-4. 숫자 변환 불가
                throw new IllegalArgumentException("숫자가 아닌 값 입력 불가");

            }
        }

        return sum;
    }
}
