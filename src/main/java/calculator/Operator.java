package calculator;

import java.util.ArrayList;

public class Operator {

    public int add(ArrayList<Integer> digits) {
        int sum = 0;
        for (int digit : digits) {
            sum += digit;
        }
        return sum;
    }

}
