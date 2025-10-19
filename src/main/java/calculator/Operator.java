package calculator;

import java.util.ArrayList;

public class Operator {

    public long execute(ArrayList<Long> digits) {
        long sum = 0;
        for (long digit : digits) {
            try {
                sum = Math.addExact(sum, digit);
            } catch (ArithmeticException e) {
                throw new ArithmeticException("계산 결과가 long의 표현 범위를 초과했습니다.");
            }
        }
        return sum;
    }

}
