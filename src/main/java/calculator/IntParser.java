package calculator;

public class IntParser {

    public int calculate(String input){
        // 빈 문자열일때 0 반환
        if(input == null || input.isEmpty()){
            return 0;
        }

        // 쉼표(,)와 콜론(:)을 구분자로 분리
        String[] numbers = input.split("[,:]");

        int sum = 0;
        for(String number : numbers){
            sum += Integer.parseInt(number.trim());
        }

        return sum;
    }
}
