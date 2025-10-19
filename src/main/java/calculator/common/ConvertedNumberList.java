package calculator.common;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

// 변환된 숫자들을 담은 객체(double로 일단 둠)
public class ConvertedNumberList {
    private final List<Double> values;
    
    public ConvertedNumberList(List<Double> values) {
        if (values == null) {
            throw new IllegalArgumentException("values는 null일 수 없습니다");
        }
        this.values = new ArrayList<>(values);
    }
    
    public ConvertedNumberList(Double... values) {
        this(Arrays.asList(values));
    }
    
    public List<Double> getValues() {
        return new ArrayList<>(values);
    }
}

