package calculator;

import java.util.List;

public class Calculator {

    /**
     * 리스트에 존재하는 수를 모두 더한다.
     *
     * @param numberList 숫자 리스트
     * @return 리스트 내 모든 숫자의 합 (리스트가 비어 있는 경우 0 반환)
     */
    public int add(List<Integer> numberList) {
        int sum = 0;

        for (Integer integer : numberList) {
            sum += integer;
        }

        return sum;
    }
}
