package calculator.common;

import java.util.Arrays;
import java.util.List;

//토큰 담는 클래스
public class Token {
    private final List<String> values;
    
    public Token(List<String> values) {
        if (values == null) {
            throw new IllegalArgumentException("values는 null일 수 없습니다");
        }
        if (values.contains(null)) {
            throw new IllegalArgumentException("null 토큰은 허용되지 않습니다");
        }
        this.values = List.copyOf(values);
    }
    
    public Token(String[] values) {
        this(Arrays.asList(values));
    }
    
    public List<String> getValues() {
        return values;
    }
    
    public String[] toArray() {
        return values.toArray(new String[0]);
    }
}