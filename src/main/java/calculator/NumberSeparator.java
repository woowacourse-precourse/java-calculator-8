package calculator;

import java.util.Arrays;

public class NumberSeparator {

    public int[] separateStringIntoNumberByDelimiter(String delimiter, String input){
        if(delimiter.isEmpty() && input.isEmpty()){
            return new int[]{0};
        }

        if(!delimiter.equals(",")){ //커스텀 문자인 경우 '//[커스텀문자]\n' 이후의 문자열을 input값으로 치환
            input = input.substring(4 + delimiter.length());
        }

        String replacedInput = input.replace(delimiter, ",");
        replacedInput = replacedInput.replace(":", ",");
        String[] tmp = replacedInput.split(",");
        return Arrays.stream(tmp)
                .mapToInt(Integer::parseInt)
                .toArray();

    }
}
