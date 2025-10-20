package calculator.model;

import java.util.List;

public class Calculator {
    public int add(List<Integer> nums){
        int result = 0;
        for(int i : nums){
            result += i;
        }

        return result;
    }
}
