package calculator.model;

import java.util.List;

public class CalculateResult {

    private final List<Integer> numberList;

    public CalculateResult(List<Integer> numberList) {
        this.numberList = numberList;
    }

    public static int calculateResult(List<Integer> numberList) {
        return numberList.stream()
            .mapToInt(Integer::intValue)
            .sum();
    }

}
