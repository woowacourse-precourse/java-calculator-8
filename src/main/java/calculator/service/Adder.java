package calculator.service;

import java.util.List;

public class Adder {
    public double add(List<Double> data){
        if (data == null) {
            throw new IllegalArgumentException("숫자 리스트가 없습니다.");
        }

        if (data.isEmpty()) {
            return 0;
        }

        return data.stream().mapToDouble(Double::doubleValue).sum();
    }
}
