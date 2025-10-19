package calculator;

public class Calculator {
    public static Double addNums(Double[] num) {
        Double result = 0.0;
        for (Double n : num) {
            result += n;
        }

        return result;
    }
}
