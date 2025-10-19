package calculator.model;

// 구분자를 기준으로 문자를 분리하는 클래스.
public class Parser {

    public String[] splitByDelimiters(String input, String customDelimiter){
        String[] strArr;

        strArr = input.split(",|:|" + customDelimiter);

        return strArr;
    }
}
