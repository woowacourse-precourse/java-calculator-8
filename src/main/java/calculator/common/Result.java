package calculator.common;

//계산 결과를 담는 클래스
public class Result {
    private final double value;
    
    public Result(double value) {
        this.value = value;
    }
    
    public double getValue() {
        return value;
    }

    public int getIntValue() {
        return (int) value;
    }
}

