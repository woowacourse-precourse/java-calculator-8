package calculator;

import camp.nextstep.edu.missionutils.Console;

public class Application {
    private static final String INPUT_MESSAGE = "덧셈할 문자열을 입력해 주세요.";

    public static void main(String[] args) {

        String value = readInput();
        int sum = calculate(value);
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

        int result =0;
        String[] numbers = value.split(",|:");
        result = sumNumber(numbers);

        return result;
    }

    private static int sumNumber(String[] numbers){
        int sum = 0;
        for (String number : numbers) {
            sum += Integer.parseInt(number);
        }
        return sum;
    }
}
