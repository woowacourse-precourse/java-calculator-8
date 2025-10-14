package calculator.model;

public class CalculateResult {

    private NumberList numberList;

    public static int calculateResult(NumberList numberList) {
        return numberList.stream()
            .mapToInt(Integer::intValue)
            .sum();
    }
}
