package calculator.model;

import java.util.ArrayList;
import java.util.List;

// 구분자를 기준으로 문자를 분리하는 클래스.
public class Parser {

    private final List<String> delimiters = new ArrayList<>(List.of(",", ":"));

    public String[] splitByDelimiters(String input, String customDelimiter){
        String[] strArr;

        for (String s : delimiters){
            if (s.equals(customDelimiter)){
                throw new IllegalArgumentException("[Error] 기본 구분자를 커스텀 구분자로 지정했습니다.");
            }
        }

        if (!customDelimiter.isEmpty()){
            delimiters.add(customDelimiter);
        }

        String regex = String.join("|", delimiters);
        strArr = input.split(regex);

        return strArr;
    }

    // 연속된 구분자의 개수를 확인하는 함수. (예외)
    public void validateNumberOfDelimiter(String input){

        for (int i=0; i<input.length() - 1; i++){
            char current = input.charAt(i);
            char next = input.charAt(i + 1);

            if (isDelimiter(current) && isDelimiter(next)){
                throw new IllegalArgumentException("[Error] 연속된 구분자가 있습니다.");
            }
        }

    }

    // 구분자 외의 문자를 사용했는지 확인하는 함수. (예외)
    public void validateUsageOfDelimiter(String input){

        for (int i=0; i<input.length(); i++){
            char current = input.charAt(i);

            if (!isDelimiter(current) && (current < '1' || current > '9') && current != '-'){
                throw new IllegalArgumentException("[Error] 숫자와 구분자 외의 다른 문자를 입력했습니다.");
            }
        }

    }

    // 해당 문자가 구분자인지 판별하는 함수.
    private boolean isDelimiter(char c){

        if (c == ',' || c == ':'){
            return true;
        }

        for (String d : delimiters){
            if(d.length() == 1 && c == d.charAt(0)){
                return true;
            }
        }

        return false;

    }

    public void isInputEndsWithDelimiter(String input){
        for (String s : delimiters){
            if (input.endsWith(s)){
                throw new IllegalArgumentException("[Error] 입력값이 구분자로 끝날 수 없습니다.");
            }
        }
    }

}
