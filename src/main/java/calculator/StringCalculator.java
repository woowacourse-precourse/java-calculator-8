package calculator;

public class StringCalculator {
    /*
        기능 2: 기본 연산, 입력 문자열 처리 (parser, delimiter)
        - 빈 값/null: "" 또는 null -> result = 0
        - 기본 구분자: , 와 :으로 문자열 분리
     */
    public double add(String text)
    {
        // 1. 빈 값/null 처리
        if (text == null || text.trim().isEmpty()){
            return 0.0;
        }

        //2. 기본 구분자(, :)로 분리
        String[] numbers = text.split("[,:]");

        //3. 분리된 문자열(숫자) 합산
        double sum = 0.0;
        for (String numStr : numbers){
            sum += Double.parseDouble(numStr.trim());
        }

        return sum;
    }
}
