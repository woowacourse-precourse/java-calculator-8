package calculator.model;

public class Calculator {
    public int add(String input){
        // 합 기본 값
        int sum = 0;

        // 기본 구분자
        String separator = ",:";

        if(input.isEmpty()) sum = 0; // 문자열 입력을 하지 않았을 경우
        else{
            // 커스텀 구분자
            if(input.contains("//") && input.contains("\\n")){
                int start = input.indexOf("//") + 2;
                int end = input.indexOf("\\n");
                String customSeparator = input.substring(start, end);
                separator += customSeparator;
                input = input.replace("//" + customSeparator + "\\n", "");
            }
            // 기본 구분자(쉼표, 콜론)로 문자열 분리
            String[] stringNumbers = input.split("["+ separator + "]");
            int[] numbers = new int[stringNumbers.length];

            for(int i = 0; i < stringNumbers.length; i++){
                if (stringNumbers[i].matches("\\d+")) {  // 음수 허용 X
                    numbers[i] = Integer.parseInt(stringNumbers[i]);
                } else {
                    throw new IllegalArgumentException("숫자가 아닙니다: " + stringNumbers[i]);
                }
            }

            for(int number : numbers){
                sum += number;
            }

        }
        return sum;
    }
}
