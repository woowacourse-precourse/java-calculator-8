package calculator;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Calculator {
    public int cal(String text){
        if(text==null || text.isEmpty()){
            return 0;
        }

        // 문자열 \, 정규식에서 다시 \를 표현을 위해 \\\\n
        Matcher m = Pattern.compile("//(.)\\\\n(.*)").matcher(text);
        String[] numbers;
        if(m.find()){
            String delimiter = m.group(1);
            String patText = m.group(2);
            numbers = patText.split(delimiter);
        }
        else{
            numbers = text.split("[,:]");
        }

        int answer = 0;
        try{
            for(String st : numbers){
                int number = Integer.parseInt(st);
                if(number < 0){
                    throw new IllegalArgumentException("음수 입력 X");
                }
                answer += number;
            }
        }catch (NumberFormatException e){
            throw new IllegalArgumentException("숫자 이외의 값 X");
        }
        return answer;
    }
}
