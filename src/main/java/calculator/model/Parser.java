package calculator.model;

import java.util.ArrayList;
import java.util.List;

// 구분자를 기준으로 문자를 분리하는 클래스.
public class Parser {

    private final List<String> delimiters = new ArrayList<>(List.of(",", ":"));

    public String[] splitByDelimiters(String input, String customDelimiter){
        String[] strArr;

        if (!customDelimiter.isEmpty()){
            delimiters.add(customDelimiter);
        }

        String regex = String.join("|", delimiters);
        strArr = input.split(regex);

        return strArr;
    }

    public void validateDelimiter(String input){

        for (int i=0; i<input.length() - 1; i++){
            char current = input.charAt(i);
            char next = input.charAt(i + 1);

            if (isDelimiter(current) && isDelimiter(next)){
                throw new IllegalArgumentException("[Error] 연속된 구분자가 있습니다.");
            }
        }

    }

    private boolean isDelimiter(char c){

        if (c == ',' || c == '|'){
            return true;
        }

        for (String d : delimiters){
            if(d.length() == 1 && c == d.charAt(0)){
                return true;
            }
        }

        return false;

    }

}
