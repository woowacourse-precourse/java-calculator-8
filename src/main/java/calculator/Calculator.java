package calculator;

public class Calculator {

    public static int calculate(String[] numbers){
        int sum = 0;
        for (String number : numbers) {
            sum += Integer.parseInt(number);
        }
        return sum;
    }
}
