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

        // 2-2. 기본 구분자(, :)로 분리 -> delimiter 정의로 수정
        String delimiter = "[,:]";
        String numberText = text;

        // 3-1. 커스텀 구분자 확인
        Matcher matcher = Pattern.compile("//(.)\\\\n(.*)").matcher(text);
        if (matcher.find()){
            delimiter = matcher.group(1);
            numberText = matcher.group(2);
        }

        // 3-2. 구분자 기준 문자열 분리
        String[] numbers = numberText.split(Pattern.quote(delimiter));

        // 2-3. 분리된 문자열(숫자) 합산 -> delimiter에 따라 분기
        double sum = 0.0;
        for (String numStr : numbers){
            if (!numStr.trim().isEmpty()) {
                sum += Double.parseDouble(numStr.trim());
            }
        }

        return sum;
    }
}
