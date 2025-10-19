package calculator;

public class Calculator {

    public int calculateSum(String[] numberStrings) {
        Number sum = Number.ZERO;
        for (String number : numberStrings) {
            Number num = Number.of(number);
            sum = sum.add(num);
        }
        return sum.toInt();
    }
    
}
