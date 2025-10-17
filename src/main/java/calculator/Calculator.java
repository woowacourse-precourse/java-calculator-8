package calculator;

public class Calculator {

    public int calculateSum(String[] numberStrings) {
        int sum = 0;
        for (String number : numberStrings) {
            sum += Integer.parseInt(number);
        }
        return sum;
    }
}
