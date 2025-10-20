package calculator.model;

import java.util.List;

public class Calculator {
    public int add(List<Integer> numbers){
        int sum=0;
        for (int i = 0; i < numbers.size(); i++) {
            sum+=numbers.get(i);
        }
        System.out.println(sum);
        return sum;
    }
}
