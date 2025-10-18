package calculator;

import java.util.List;

public class Calculator {

    public int add(List<Integer> numberList) {
        int sum = 0;

        for (Integer integer : numberList) {
            sum += integer;
        }

        return sum;
    }
}
