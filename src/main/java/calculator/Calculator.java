package calculator;

import java.util.List;

/**
 * 계산 클래스
 */
public class Calculator {

    public int sum(List<Integer> numList){
        return numList.stream().mapToInt(Integer::intValue).sum();
    }
}
