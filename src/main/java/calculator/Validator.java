package calculator;

public class Validator {

    public static void validateInput(String input){
        if(input.startsWith("//")){
            int customDelimiterIndex = input.indexOf("\\n");

            if(customDelimiterIndex == -1){
                throw new IllegalArgumentException("커스텀 구분자를 위해서는 //과 \\n으로 감싸야합니다.");
            }

            String customDelimiter = input.substring(2, customDelimiterIndex);

            if (customDelimiter.isEmpty()){
                throw new IllegalArgumentException("커스텀 문자가 비어있습니다.");
            }
        }
    }

    public static void validateNumber(String[] numbers){
        for(String number : numbers){
            if(!number.matches("^[0-9]+$")){
                throw new IllegalArgumentException("커스텀 문자 외의 특수문자는 입력 불가합니다");
            }

            if(Integer.parseInt(number) < 0){
                throw new IllegalArgumentException("음수는 입력 불가합니다.");
            }
        }
    }
}
