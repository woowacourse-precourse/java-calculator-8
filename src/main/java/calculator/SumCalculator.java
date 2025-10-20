package calculator;

import java.util.Arrays;

public class SumCalculator {
    public int calcSum(int[] arr){
        return Arrays.stream(arr).sum();
    }
}
