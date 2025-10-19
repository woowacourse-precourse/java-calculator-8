package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    private static final String INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요.";
    private static final String OUTPUT_MESSAGE = "결과 : ";
    public static void main(String[] args) {

        String value = readInput();
        int sum = calculate(value);
        System.out.println(OUTPUT_MESSAGE + sum);
    }

    private static String readInput(){
        System.out.println(INPUT_MESSAGE);
        String inputFirst = Console.readLine();

        return inputFirst;
    }

    private static int calculate(String value){
        if(value.isEmpty()){
            return 0;
        }

        if(value.matches("\\d+")){
            int num = Integer.parseInt(value);
            return num;
        }

        int result = 0;
        if(value.contains("\\n")){
            String[] custom = value.split("\\\\n");
            char customDelimiter = custom[0].charAt(custom[0].length()-1);
            String[] customNumbers = custom[1].split(String.valueOf(customDelimiter)+ "+");
            result = sumNumber(customNumbers);
        }
        else if(value.contains(",") || value.contains(":")){
            String[] numbers = value.split(",+|:+");
            result = sumNumber(numbers);
        }
        else{
            throw new IllegalArgumentException("잘못된 값을 입력했습니다.");
        }

        return result;
    }

    private static int sumNumber(String[] numbers){
        int result = 0;
        for (String number : numbers) {
            checkNumber(number);
            int num = Integer.parseInt(number);
            checkNegative(num);
            result += num;
        }
        return result;
    }

    private static void checkNegative(int number){
        if(number < 0){
            throw new IllegalArgumentException("음수 값을 입력했습니다.");
        }
    }

    private static void checkNumber(String value){
        if(!value.matches("[+-]?\\d+")){
            throw new IllegalArgumentException("숫자가 아닌 값을 입력했습니다.");
            }
    }
}
